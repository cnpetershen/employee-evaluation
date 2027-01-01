package com.example.employeevaluation.controller;

import com.example.employeevaluation.entity.Employee;
import com.example.employeevaluation.entity.ScoreItem;
import com.example.employeevaluation.service.EmployeeService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService service;

    // 列表（可带关键词分页）
    @GetMapping
    public List<Employee> list(@RequestParam(required = false) String keyword, @RequestParam(required = false) String month){
        List<Employee> all = service.list(month);
        if(keyword==null || keyword.isBlank()) return all;
        String key = keyword.toLowerCase();
        return all.stream()
                .filter(e -> e.getName().toLowerCase().contains(key)
                        || e.getNumber().toLowerCase().contains(key)
                        || e.getPosition().toLowerCase().contains(key))
                .toList();
    }

    // 单条详情
    @GetMapping("/{id}")
    public Employee one(@PathVariable Integer id, @RequestParam String month){
        return service.get(id, month);
    }

    // 保存加分减分
    @PostMapping("/{id}")
    public void save(@PathVariable Integer id,
                     @RequestBody ScoreSaveDTO dto,
                     @RequestParam String month){
        service.save(id, dto.getPlus(), dto.getMinus(), month);
    }

    @Data
    public static class ScoreSaveDTO {
        private List<ScoreItem> plus;
        private List<ScoreItem> minus;
    }
}