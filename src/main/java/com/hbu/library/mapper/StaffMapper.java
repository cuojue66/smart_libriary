package com.hbu.library.mapper;

import com.hbu.library.domain.LoginUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface StaffMapper {

    @Select("""
            SELECT staff_id AS id, staff_no AS login_name, name AS display_name,
                   password_hash, role, status
              FROM staff
             WHERE staff_no = #{staffNo}
            """)
    LoginUser findByStaffNo(@Param("staffNo") String staffNo);
}
