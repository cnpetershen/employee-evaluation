# employee-evaluation

部门绩效评价系统。This is the output from my first vibe-coding attempt back in 2025, built for department performance management.

## 技术栈

- Spring Boot 3.4.8 / Java 21 / Gradle
- MyBatis + MySQL
- 静态前端页面（index.html / login.html），含登录与验证码

## 运行

1. 创建 MySQL 数据库 `emp_evaluation`，执行 `src/main/resources/db/schema.sql`（及 `db.sql`）
2. 设置环境变量 `DB_PASSWORD` 为本地 MySQL 密码
3. `./gradlew bootRun`，访问 http://localhost:8081

注：`gradle/wrapper/gradle-wrapper.jar` 为二进制文件未入库，首次构建可用本地 Gradle 生成 wrapper（`gradle wrapper`）。
