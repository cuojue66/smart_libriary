package com.hbu.library.mapper;

import com.hbu.library.domain.LoginUser;
import com.hbu.library.domain.ReaderRow;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ReaderMapper {

    @Select("""
            <script>
            SELECT * FROM v_reader_account
            <where>
                <if test="keyword != null and keyword != ''">
                    AND (name LIKE CONCAT('%', #{keyword}, '%')
                         OR card_no LIKE CONCAT('%', #{keyword}, '%')
                         OR college LIKE CONCAT('%', #{keyword}, '%'))
                </if>
            </where>
            ORDER BY card_no
            LIMIT 100
            </script>
            """)
    List<ReaderRow> search(@Param("keyword") String keyword);

    @Select("SELECT * FROM v_reader_account WHERE reader_id = #{readerId}")
    ReaderRow findById(@Param("readerId") Long readerId);

    @Select("""
            SELECT reader_id AS id, card_no AS login_name, name AS display_name,
                   password_hash, 'READER' AS role, status
              FROM reader
             WHERE card_no = #{cardNo}
            """)
    LoginUser findLoginUser(@Param("cardNo") String cardNo);

    @Update("UPDATE reader SET status = #{status} WHERE reader_id = #{readerId}")
    int updateStatus(@Param("readerId") Long readerId, @Param("status") String status);
}
