package com.hbu.library.mapper;

import com.hbu.library.domain.ConfigItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ConfigMapper {

    @Select("SELECT * FROM sys_config ORDER BY config_key")
    List<ConfigItem> findAll();

    @Select("SELECT config_value FROM sys_config WHERE config_key = #{key}")
    String findValue(@Param("key") String key);

    @Update("UPDATE sys_config SET config_value = #{value} WHERE config_key = #{key}")
    int update(@Param("key") String key, @Param("value") String value);
}
