package com.hbu.library.mapper;

import com.hbu.library.domain.NoticeRow;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface NoticeMapper {

    @Select("""
            SELECT notice_id, notice_type, title, content, is_read, created_at
              FROM notice
             WHERE reader_id = #{readerId}
             ORDER BY created_at DESC
             LIMIT #{limit}
            """)
    List<NoticeRow> findLatest(@Param("readerId") Long readerId, @Param("limit") int limit);

    @Update("UPDATE notice SET is_read = 1 WHERE reader_id = #{readerId} AND is_read = 0")
    int markAllRead(@Param("readerId") Long readerId);
}
