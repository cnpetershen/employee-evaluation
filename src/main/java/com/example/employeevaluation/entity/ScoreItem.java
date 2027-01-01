package com.example.employeevaluation.entity;

import lombok.Data;

@Data
public class ScoreItem {
    private Integer id;
    private String reason;
    private Integer score;
    private String month;
}