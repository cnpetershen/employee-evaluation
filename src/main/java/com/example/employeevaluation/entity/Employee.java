package com.example.employeevaluation.entity;

import lombok.Data;

import java.util.List;

@Data
public class Employee {
    private Integer id;
    private String name;
    private String number;
    private String position;
    

    // 加分、减分列表（由 MyBatis 子查询填充）
    private List<ScoreItem> plus;
    private List<ScoreItem> minus;

    /* 以下三个方法仅用于前端/业务逻辑计算，不需要 MyBatis 映射，也不存在 getScore() 解析问题 */
    public int getTotalPlus() {
        return plus == null ? 0 : plus.stream().mapToInt(ScoreItem::getScore).sum();
    }
    public int getTotalMinus() {
        return minus == null ? 0 : minus.stream().mapToInt(ScoreItem::getScore).sum();
    }
    public int getNetScore() {
        return getTotalPlus() - getTotalMinus();
    }
}