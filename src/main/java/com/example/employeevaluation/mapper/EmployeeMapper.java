package com.example.employeevaluation.mapper;

import com.example.employeevaluation.entity.Employee;
import com.example.employeevaluation.entity.ScoreItem;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EmployeeMapper {

    /* 主查询：一次性查出员工 + 子查询填充 plus/minus */
    @Select("SELECT id, name, number, position, #{month} as month FROM employee ORDER BY id")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "plus",
                    javaType = List.class,
                    column = "{empId=id, month=month}",
                    many = @Many(select = "selectPlusByEmpId")),
            @Result(property = "minus",
                    javaType = List.class,
                    column = "{empId=id, month=month}",
                    many = @Many(select = "selectMinusByEmpId"))
    })
    List<Employee> findAll(@Param("month") String month);

    /* 单条查询（同理） */
    @Select("SELECT id, name, number, position, #{month} as month FROM employee WHERE id = #{id}")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "plus",  column = "{empId=id, month=month}", many = @Many(select = "selectPlusByEmpId")),
            @Result(property = "minus", column = "{empId=id, month=month}", many = @Many(select = "selectMinusByEmpId"))
    })
    Employee findById(@Param("id") Integer id, @Param("month") String month);

    /* 子查询：加分 */
    @Select("SELECT reason, score, month FROM employee_score WHERE employee_id = #{empId} AND type = 'PLUS' AND month = #{month}")
    List<ScoreItem> selectPlusByEmpId(@Param("empId") Integer empId, @Param("month") String month);

    /* 子查询：减分 */
    @Select("SELECT reason, score, month FROM employee_score WHERE employee_id = #{empId} AND type = 'MINUS' AND month = #{month}")
    List<ScoreItem> selectMinusByEmpId(@Param("empId") Integer empId, @Param("month") String month);

    /* 删除员工指定月份的评分记录 */
    @Delete("DELETE FROM employee_score WHERE employee_id = #{empId} AND month = #{month}")
    void deleteScoresByEmpIdAndMonth(@Param("empId") Integer empId, @Param("month") String month);

    /* 批量插入加分记录 */
    @Insert("<script>" +
            "INSERT INTO employee_score (employee_id, reason, score, type, month) VALUES " +
            "<foreach collection='list' item='item' separator=','>" +
            "(#{empId}, #{item.reason}, #{item.score}, 'PLUS', #{month})" +
            "</foreach>" +
            "</script>")
    void insertPlus(@Param("empId") Integer empId, @Param("list") List<ScoreItem> plus, @Param("month") String month);

    /* 批量插入减分记录 */
    @Insert("<script>" +
            "INSERT INTO employee_score (employee_id, reason, score, type, month) VALUES " +
            "<foreach collection='list' item='item' separator=','>" +
            "(#{empId}, #{item.reason}, #{item.score}, 'MINUS', #{month})" +
            "</foreach>" +
            "</script>")
    void insertMinus(@Param("empId") Integer empId, @Param("list") List<ScoreItem> minus, @Param("month") String month);

}