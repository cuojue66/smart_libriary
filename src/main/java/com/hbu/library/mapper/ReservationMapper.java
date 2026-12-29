package com.hbu.library.mapper;

import com.hbu.library.domain.ReservationRow;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ReservationMapper {

    @Select("""
            SELECT * FROM v_reservation_queue
             ORDER BY book_id, queue_position
             LIMIT 200
            """)
    List<ReservationRow> findAll();

    @Select("""
            SELECT * FROM v_reservation_queue
             WHERE reader_id = #{readerId}
             ORDER BY book_id, queue_position
            """)
    List<ReservationRow> findByReader(@Param("readerId") Long readerId);

    @Select("""
            SELECT * FROM v_reservation_queue
             WHERE book_id = #{bookId}
             ORDER BY queue_position
            """)
    List<ReservationRow> findByBook(@Param("bookId") Long bookId);

    @Select("SELECT * FROM v_reservation_queue WHERE reservation_id = #{reservationId}")
    ReservationRow findById(@Param("reservationId") Long reservationId);
}
