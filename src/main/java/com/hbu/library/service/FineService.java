package com.hbu.library.service;

import com.hbu.library.domain.OperationResult;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Map;

/**
 * 罚款业务：缴纳罚款。
 */
@Service
public class FineService {

    private final JdbcTemplate jdbcTemplate;

    public FineService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * @param readerId 读者本人缴费时传 readerId，馆员代收时传 null
     */
    public OperationResult pay(long fineId, Long readerId, Integer staffId) {
        return jdbcTemplate.execute((ConnectionCallback<OperationResult>) con -> {
            try (CallableStatement cs = con.prepareCall("{call sp_pay_fine(?,?,?,?,?)}")) {
                cs.setLong(1, fineId);
                if (readerId == null) {
                    cs.setNull(2, Types.BIGINT);
                } else {
                    cs.setLong(2, readerId);
                }
                if (staffId == null) {
                    cs.setNull(3, Types.INTEGER);
                } else {
                    cs.setInt(3, staffId);
                }
                cs.registerOutParameter(4, Types.DECIMAL);
                cs.registerOutParameter(5, Types.VARCHAR);
                cs.execute();

                BigDecimal amount = cs.getBigDecimal(4);
                String msg = cs.getString(5);
                Map<String, Object> data = OperationResult.data("amount", amount);
                return new OperationResult(msg != null && msg.startsWith("缴费成功"), msg, data);
            } catch (SQLException e) {
                return OperationResult.fail("缴费失败：" + e.getMessage());
            }
        });
    }
}
