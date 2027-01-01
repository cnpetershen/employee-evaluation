package com.example.employeevaluation.controller;

import com.example.employeevaluation.entity.UserAccount;
import com.example.employeevaluation.service.CaptchaService;
import com.example.employeevaluation.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final CaptchaService captchaService;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> req) {
        String username = req.get("username");
        String password = req.get("password");
        String captcha = req.get("captcha");
        String sessionId = req.get("sessionId");

        System.out.println("登录请求参数: username=" + username + ", password=" + password + ", captcha=" + captcha + ", sessionId=" + sessionId);

        // 验证验证码
        boolean isCaptchaValid = captchaService.validateCaptcha(sessionId, captcha);

        if (!isCaptchaValid) {
            System.out.println("验证码验证失败: sessionId=" + sessionId + ", captcha=" + captcha);
            return Map.of("code", 400, "msg", "验证码错误");
        }

        System.out.println("验证码验证成功，开始验证账号密码");
        UserAccount user = userService.login(username, password);
        if (user == null) {
            System.out.println("账号或密码错误: 未找到匹配的用户 - username=" + username + ", password=" + password);
            // 检查用户是否存在
            UserAccount existingUser = userService.findByUsername(username);
            if (existingUser == null) {
                System.out.println("用户不存在: username=" + username);
            } else {
                System.out.println("用户存在，但密码不匹配: username=" + username);
            }
            return Map.of("code", 401, "msg", "账号或密码错误");
        }
        System.out.println("登录成功: username=" + username);
        return Map.of("code", 200, "data", Map.of(
                "username", user.getUsername(),
                "canEdit", userService.canEdit(username),
                "token", "dummy-token-" + System.currentTimeMillis() // 实际应用中需要生成真实token
        ));
    }
}