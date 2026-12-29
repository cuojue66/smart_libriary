package com.hbu.library.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * 统计查询：全部基于视图与聚合 SQL，供首页与报表页使用。
 */
@Mapper
public interface StatsMapper {

    @Select("""
            SELECT (SELECT COUNT(*) FROM book)                                  AS books,
                   (SELECT COUNT(*) FROM book_copy)                             AS copies,
                   (SELECT COUNT(*) FROM reader)                                AS readers,
                   (SELECT COUNT(*) FROM loan WHERE return_date IS NULL)        AS active_loans,
                   (SELECT COUNT(*) FROM loan
                     WHERE return_date IS NULL AND due_date < CURDATE())        AS overdue_loans,
                   (SELECT COALESCE(SUM(amount), 0) FROM fine
                     WHERE status = 'UNPAID')                                   AS unpaid_fine,
                   (SELECT COUNT(*) FROM reservation
                     WHERE status IN ('WAITING', 'READY'))                      AS reservations,
                   (SELECT COUNT(*) FROM loan WHERE borrow_date = CURDATE())    AS today_borrow,
                   (SELECT COUNT(*) FROM loan WHERE return_date = CURDATE())    AS today_return
            """)
    Map<String, Object> dashboard();

    @Select("SELECT * FROM v_monthly_stats ORDER BY stat_month")
    List<Map<String, Object>> monthly();

    @Select("SELECT * FROM v_book_rank ORDER BY loan_rank, book_id LIMIT 10")
    List<Map<String, Object>> bookRank();

    @Select("""
            SELECT c.name AS category_name, COUNT(l.loan_id) AS loan_count
              FROM category c
              JOIN book b ON b.category_id = c.category_id
              LEFT JOIN loan l ON l.book_id = b.book_id
             GROUP BY c.category_id, c.name
             ORDER BY loan_count DESC
             LIMIT 8
            """)
    List<Map<String, Object>> categoryStats();

    @Select("""
            SELECT r.name AS reader_name, r.card_no, COUNT(l.loan_id) AS loan_count
              FROM reader r JOIN loan l ON l.reader_id = r.reader_id
             GROUP BY r.reader_id, r.name, r.card_no
             ORDER BY loan_count DESC, r.card_no
             LIMIT 10
            """)
    List<Map<String, Object>> topReaders();

    @Select("""
            SELECT CASE fine_type
                       WHEN 'OVERDUE' THEN '逾期罚金'
                       WHEN 'COMPENSATION' THEN '遗失赔偿'
                       ELSE '污损赔偿' END AS type_name,
                   CASE status
                       WHEN 'UNPAID' THEN '未缴纳'
                       WHEN 'PAID' THEN '已缴纳'
                       ELSE '已减免' END AS status_name,
                   COUNT(*) AS cnt,
                   COALESCE(SUM(amount), 0) AS amount
              FROM fine
             GROUP BY fine_type, status
            """)
    List<Map<String, Object>> fineStats();
}
