package com.example.employeevaluation.service;

import com.example.employeevaluation.entity.Employee;
import com.example.employeevaluation.entity.ScoreItem;
import com.example.employeevaluation.mapper.EmployeeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeMapper mapper;

    public List<Employee> list(String month) { return mapper.findAll(month); }

    public Employee get(Integer id, String month){ return mapper.findById(id, month); }

    @Transactional
    public void save(Integer empId, List<ScoreItem> plus, List<ScoreItem> minus, String month) {

        List<ScoreItem> validPlus = plus.stream()
                .filter(p -> p.getReason() != null && !p.getReason().isBlank() && p.getScore() > 0)
                .toList();
        List<ScoreItem> validMinus = minus.stream()
                .filter(m -> m.getReason() != null && !m.getReason().isBlank() && m.getScore() > 0)
                .toList();


        mapper.deleteScoresByEmpIdAndMonth(empId, month);

        if (!validPlus.isEmpty())  mapper.insertPlus(empId, validPlus, month);
        if (!validMinus.isEmpty()) mapper.insertMinus(empId, validMinus, month);
    }
}