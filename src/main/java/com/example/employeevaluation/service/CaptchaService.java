package com.example.employeevaluation.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

@Service
public class CaptchaService {
    // 存储验证码会话
    private final Map<String, String> captchaStore = new HashMap<>();
    // 验证码过期时间（毫秒）
    private static final long EXPIRATION_TIME = 5 * 60 * 1000; // 5分钟

    /**
     * 生成新的验证码
     * @return 包含会话ID和验证码的Map
     */
    public Map<String, String> generateCaptcha() {
        // 生成随机验证码
        String captcha = generateRandomString(5);
        // 生成会话ID
        String sessionId = UUID.randomUUID().toString();
        // 存储验证码
        captchaStore.put(sessionId, captcha);
        // 启动过期清理线程
        scheduleCleanup(sessionId);
        return Map.of("sessionId", sessionId, "captcha", captcha);
    }

    /**
     * 验证验证码
     * @param sessionId 会话ID
     * @param captcha 验证码
     * @return 是否验证通过
     */
    public boolean validateCaptcha(String sessionId, String captcha) {
        if (sessionId == null || captcha == null) {
            return false;
        }
        String storedCaptcha = captchaStore.get(sessionId);
        if (storedCaptcha == null) {
            return false;
        }
        // 验证通过后移除验证码
        captchaStore.remove(sessionId);
        return storedCaptcha.equalsIgnoreCase(captcha);
    }

    /**
     * 生成随机字符串
     * @param length 字符串长度
     * @return 随机字符串
     */
    private String generateRandomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    /**
     * 安排验证码过期清理
     * @param sessionId 会话ID
     */
    private void scheduleCleanup(String sessionId) {
        new Thread(() -> {
            try {
                Thread.sleep(EXPIRATION_TIME);
                captchaStore.remove(sessionId);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }
}