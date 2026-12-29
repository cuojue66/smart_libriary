package com.hbu.library.mapper;

import com.hbu.library.domain.LoanRow;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface LoanMapper {

    @Select("""
            SELECT * FROM v_loan_detail
             WHERE reader_id = #{readerId}
             ORDER BY borrow_date DESC, loan_id DESC
             LIMIT 100
            """)
    List<LoanRow> findByReader(@Param("readerId") Long readerId);

    @Select("""
            SELECT * FROM v_loan_detail
             WHERE reader_id = #{readerId} AND return_date IS NULL
             ORDER BY due_date
            """)
    List<LoanRow> findActiveByReader(@Param("readerId") Long readerId);

    @Select("""
            SELECT * FROM v_loan_detail
             ORDER BY borrow_date DESC, loan_id DESC
             LIMIT #{limit}
            """)
    List<LoanRow> findRecent(@Param("limit") int limit);

    @Select("""
            SELECT * FROM v_overdue_loan
             ORDER BY overdue_days DESC, due_date
             LIMIT 200
            """)
    List<LoanRow> findOverdue();

    @Select("SELECT * FROM v_loan_detail WHERE loan_id = #{loanId}")
    LoanRow findById(@Param("loanId") Long loanId);
}
