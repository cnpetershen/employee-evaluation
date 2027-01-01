package com.example.employeevaluation.controller;

import com.example.employeevaluation.service.CaptchaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class CaptchaController {
    private final CaptchaService captchaService;

    /**
     * 生成验证码图片
     * @return 包含会话ID和Base64编码图片的响应
     */
    @GetMapping("/captcha")
    public Map<String, Object> getCaptcha() {
        // 生成验证码文本
        Map<String, String> captchaData = captchaService.generateCaptcha();
        String sessionId = captchaData.get("sessionId");
        String captchaText = captchaData.get("captcha");

        // 生成验证码图片
        BufferedImage image = generateCaptchaImage(captchaText);

        // 转换为Base64
        String base64Image = convertImageToBase64(image);

        return Map.of(
                "code", 200,
                "data", Map.of(
                        "sessionId", sessionId,
                        "captcha", base64Image
                )
        );
    }

    /**
     * 生成验证码图片
     * @param captchaText 验证码文本
     * @return 验证码图片
     */
    private BufferedImage generateCaptchaImage(String captchaText) {
        int width = 120;
        int height = 40;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = image.createGraphics();

        // 设置背景
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, width, height);

        // 设置字体
        g2d.setFont(new Font("Arial", Font.BOLD, 20));

        // 绘制验证码文本
        g2d.setColor(Color.BLACK);
        int x = 20;
        int y = 25;
        for (char c : captchaText.toCharArray()) {
            // 随机旋转角度
            double theta = Math.random() * 0.4 - 0.2;
            g2d.rotate(theta, x, y);
            g2d.drawString(String.valueOf(c), x, y);
            g2d.rotate(-theta, x, y);
            x += 20;
        }

        // 添加干扰线
        g2d.setColor(Color.LIGHT_GRAY);
        for (int i = 0; i < 3; i++) {
            int x1 = (int) (Math.random() * width);
            int y1 = (int) (Math.random() * height);
            int x2 = (int) (Math.random() * width);
            int y2 = (int) (Math.random() * height);
            g2d.drawLine(x1, y1, x2, y2);
        }

        // 添加噪点
        for (int i = 0; i < 50; i++) {
            int x1 = (int) (Math.random() * width);
            int y1 = (int) (Math.random() * height);
            g2d.fillRect(x1, y1, 1, 1);
        }

        g2d.dispose();
        return image;
    }

    /**
     * 将图片转换为Base64编码
     * @param image 图片
     * @return Base64编码的图片
     */
    private String convertImageToBase64(BufferedImage image) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            ImageIO.write(image, "png", baos);
            byte[] imageBytes = baos.toByteArray();
            return Base64.getEncoder().encodeToString(imageBytes);
        } catch (IOException e) {
            throw new RuntimeException("Failed to convert image to base64", e);
        }
    }
}