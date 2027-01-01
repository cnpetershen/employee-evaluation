package com.example.employeevaluation.mapper;

// 由于原导入无法解析，需确认 UserAccount 类是否存在且包路径正确。
// 若类路径无误，需确保该类已被正确创建。此处假设路径无误，暂时保留导入语句。
import com.example.employeevaluation.entity.UserAccount;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserAccountMapper {

    @Select("SELECT * FROM user_account WHERE username = #{username} AND password = #{password}")
    UserAccount findByUsernameAndPassword(@Param("username") String username, @Param("password") String password);

    @Select("SELECT * FROM user_account WHERE username = #{username}")
    UserAccount findByUsername(@Param("username") String username);

    @Insert("INSERT INTO user_account(username, password, can_edit) VALUES(#{username}, #{password}, #{canEdit}) ")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(UserAccount user);

    @Select("SELECT can_edit FROM user_account WHERE username = #{username}")
    Boolean getCanEditByUsername(@Param("username") String username);
}