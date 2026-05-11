package com.xxx.compliance.mapper;

import com.xxx.compliance.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {
    int insert(User user);
    int update(User user);
    int delete(@Param("id") Long id);
    User selectById(@Param("id") Long id);
    User selectByUsername(@Param("username") String username);
    List<User> selectAll();
}
