package com.example.employeevaluation.service;

import com.example.employeevaluation.entity.UserAccount;
import com.example.employeevaluation.mapper.UserAccountMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserAccountMapper mapper;

    public UserAccount login(String username, String password) {
        // 密码已经在前端进行了MD5加密，这里不再重复加密
        return mapper.findByUsernameAndPassword(username, password);
    }

    public Boolean canEdit(String username) {
        return mapper.getCanEditByUsername(username) != null && mapper.getCanEditByUsername(username);
    }

    public UserAccount findByUsername(String username) {
        return mapper.findByUsername(username);
    }

    /* 简单 MD5（示例用） */
    private String md5(String raw) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
            byte[] bytes = md.digest(raw.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) { throw new RuntimeException(e); }
    }
}