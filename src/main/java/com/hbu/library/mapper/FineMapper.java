package com.hbu.library.mapper;

import com.hbu.library.domain.FineRow;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface FineMapper {

    @Select("""
            SELECT * FROM v_fine_detail
             ORDER BY (status = 'UNPAID') DESC, created_at DESC
             LIMIT 200
            """)
    List<FineRow> findAll();

    @Select("""
            SELECT * FROM v_fine_detail
             WHERE reader_id = #{readerId}
             ORDER BY created_at DESC
            """)
    List<FineRow> findByReader(@Param("readerId") Long readerId);

    @Select("SELECT * FROM v_fine_detail WHERE fine_id = #{fineId}")
    FineRow findById(@Param("fineId") Long fineId);
}
