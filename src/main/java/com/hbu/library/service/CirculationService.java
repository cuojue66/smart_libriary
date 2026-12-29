package com.hbu.library.service;

import com.hbu.library.domain.OperationResult;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.Map;

/**
 * 流通业务：借书、还书、续借、遗失登记。
 * 所有业务规则与事务边界都在数据库存储过程中实现，应用层只负责参数绑定与结果解析，
 * 从而保证网页端、批处理、命令行调用同一套规则。
 */
@Service
public class CirculationService {

    private final JdbcTemplate jdbcTemplate;

    public CirculationService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public OperationResult borrow(String cardNo, String barcode, int staffId) {
        return jdbcTemplate.execute((ConnectionCallback<OperationResult>) con -> {
            try (CallableStatement cs = con.prepareCall("{call sp_borrow_book(?,?,?,?,?,?)}")) {
                cs.setString(1, cardNo);
                cs.setString(2, barcode);
                cs.setInt(3, staffId);
                cs.registerOutParameter(4, Types.BIGINT);
                cs.registerOutParameter(5, Types.DATE);
                cs.registerOutParameter(6, Types.VARCHAR);
                cs.execute();

                long loanId = cs.getLong(4);
                boolean loanIdNull = cs.wasNull();
                Date due = cs.getDate(5);
                String msg = cs.getString(6);

                Map<String, Object> data = OperationResult.data(
                        "loanId", loanIdNull ? null : loanId,
                        "dueDate", due == null ? null : due.toLocalDate());
                return new OperationResult(msg != null && msg.startsWith("借书成功"), msg, data);
            } catch (SQLException e) {
                return OperationResult.fail("借书失败：" + e.getMessage());
            }
        });
    }

    public OperationResult returnBook(String barcode, int staffId) {
        return jdbcTemplate.execute((ConnectionCallback<OperationResult>) con -> {
            try (CallableStatement cs = con.prepareCall("{call sp_return_book(?,?,?,?,?)}")) {
                cs.setString(1, barcode);
                cs.setInt(2, staffId);
                cs.registerOutParameter(3, Types.INTEGER);
                cs.registerOutParameter(4, Types.DECIMAL);
                cs.registerOutParameter(5, Types.VARCHAR);
                cs.execute();

                int days = cs.getInt(3);
                java.math.BigDecimal fine = cs.getBigDecimal(4);
                String msg = cs.getString(5);

                Map<String, Object> data = OperationResult.data(
                        "overdueDays", days,
                        "fine", fine);
                return new OperationResult(msg != null && msg.startsWith("还书成功"), msg, data);
            } catch (SQLException e) {
                return OperationResult.fail("还书失败：" + e.getMessage());
            }
        });
    }

    public OperationResult renew(long loanId, long readerId) {
        return jdbcTemplate.execute((ConnectionCallback<OperationResult>) con -> {
            try (CallableStatement cs = con.prepareCall("{call sp_renew_loan(?,?,?,?)}")) {
                cs.setLong(1, loanId);
                cs.setLong(2, readerId);
                cs.registerOutParameter(3, Types.DATE);
                cs.registerOutParameter(4, Types.VARCHAR);
                cs.execute();

                Date newDue = cs.getDate(3);
                String msg = cs.getString(4);
                LocalDate due = newDue == null ? null : newDue.toLocalDate();
                return new OperationResult(msg != null && msg.startsWith("续借成功"),
                        msg, OperationResult.data("newDueDate", due));
            } catch (SQLException e) {
                return OperationResult.fail("续借失败：" + e.getMessage());
            }
        });
    }

    public OperationResult reportLost(String barcode, int staffId) {
        return jdbcTemplate.execute((ConnectionCallback<OperationResult>) con -> {
            try (CallableStatement cs = con.prepareCall("{call sp_report_lost(?,?,?,?)}")) {
                cs.setString(1, barcode);
                cs.setInt(2, staffId);
                cs.registerOutParameter(3, Types.DECIMAL);
                cs.registerOutParameter(4, Types.VARCHAR);
                cs.execute();

                java.math.BigDecimal amount = cs.getBigDecimal(3);
                String msg = cs.getString(4);
                return new OperationResult(msg != null && msg.startsWith("遗失登记完成"),
                        msg, OperationResult.data("amount", amount));
            } catch (SQLException e) {
                return OperationResult.fail("赔偿登记失败：" + e.getMessage());
            }
        });
    }
}
