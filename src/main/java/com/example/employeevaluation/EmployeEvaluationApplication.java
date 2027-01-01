package com.example.employeevaluation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class EmployeEvaluationApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmployeEvaluationApplication.class, args);
    }

}
