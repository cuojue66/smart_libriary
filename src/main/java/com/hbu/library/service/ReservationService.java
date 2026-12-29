package com.hbu.library.service;

import com.hbu.library.domain.OperationResult;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Map;

/**
 * 预约业务：预约、取消预约。
 */
@Service
public class ReservationService {

    private final JdbcTemplate jdbcTemplate;

    public ReservationService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public OperationResult reserve(String cardNo, long bookId) {
        return jdbcTemplate.execute((ConnectionCallback<OperationResult>) con -> {
            try (CallableStatement cs = con.prepareCall("{call sp_reserve_book(?,?,?,?,?)}")) {
                cs.setString(1, cardNo);
                cs.setLong(2, bookId);
                cs.registerOutParameter(3, Types.BIGINT);
                cs.registerOutParameter(4, Types.INTEGER);
                cs.registerOutParameter(5, Types.VARCHAR);
                cs.execute();

                long resId = cs.getLong(3);
                boolean resIdNull = cs.wasNull();
                int queue = cs.getInt(4);
                String msg = cs.getString(5);

                Map<String, Object> data = OperationResult.data(
                        "reservationId", resIdNull ? null : resId,
                        "queueNo", queue);
                return new OperationResult(msg != null && msg.startsWith("预约成功"), msg, data);
            } catch (SQLException e) {
                return OperationResult.fail("预约失败：" + e.getMessage());
            }
        });
    }

    public OperationResult cancel(long reservationId, long readerId) {
        return jdbcTemplate.execute((ConnectionCallback<OperationResult>) con -> {
            try (CallableStatement cs = con.prepareCall("{call sp_cancel_reservation(?,?,?)}")) {
                cs.setLong(1, reservationId);
                cs.setLong(2, readerId);
                cs.registerOutParameter(3, Types.VARCHAR);
                cs.execute();
                String msg = cs.getString(3);
                return new OperationResult(msg != null && msg.startsWith("预约已取消"), msg, null);
            } catch (SQLException e) {
                return OperationResult.fail("取消失败：" + e.getMessage());
            }
        });
    }
}
