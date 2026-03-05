# Spring Boot Dotenv Starter

🍃 自动加载 `.env` 文件到 Spring Boot 应用

[![Maven Central](https://img.shields.io/badge/version-1.0.0-blue.svg)](https://github.com/WilliamsMinchen/spring-boot-dotenv-starter)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-green.svg)](https://spring.io/projects/spring-boot)
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

---

## 🚀 快速开始

### 1. 添加依赖

```xml
<dependency>
    <groupId>com.agentforge</groupId>
    <artifactId>spring-boot-dotenv-starter</artifactId>
    <version>1.0.0</version>
</dependency>
```

### 2. 创建 .env 文件

在项目根目录创建 `.env` 文件：

```bash
# 数据库配置
DATABASE_URL=jdbc:mysql://localhost:3306/mydb
DATABASE_USERNAME=root
DATABASE_PASSWORD=secret123

# API 配置
API_KEY=your-api-key-here
API_SECRET=your-api-secret

# 自定义配置
APP_NAME=MyApplication
APP_ENV=development
```

### 3. 使用配置

```java
@RestController
public class MyController {

    @Value("${DATABASE_URL}")
    private String databaseUrl;

    @Value("${API_KEY}")
    private String apiKey;

    @Value("${APP_NAME:DefaultApp}")
    private String appName;

    @GetMapping("/config")
    public Map<String, String> getConfig() {
        Map<String, String> config = new HashMap<>();
        config.put("database", databaseUrl);
        config.put("api", apiKey);
        config.put("app", appName);
        return config;
    }
}
```

---

## ⚙️ 配置选项

| 配置项 | 默认值 | 说明 |
|--------|--------|------|
| `spring.dotenv.enabled` | `true` | 是否启用 .env 加载 |
| `spring.dotenv.directory` | 当前工作目录 | .env 文件所在目录 |
| `spring.dotenv.filename` | `.env` | .env 文件名 |
| `spring.dotenv.ignore-if-missing` | `true` | 文件不存在时是否忽略 |
| `spring.dotenv.override-system-properties` | `false` | 是否覆盖系统属性 |

**application.properties 示例**:

```properties
spring.dotenv.enabled=true
spring.dotenv.directory=file:/etc/myapp
spring.dotenv.filename=.env.prod
spring.dotenv.ignore-if-missing=false
```

---

## 🎯 特性

### ✅ 自动加载
- Spring Boot 启动时自动加载 `.env` 文件
- 无需手动配置
- 零代码侵入

### ✅ 多环境支持
```bash
.env.dev      # 开发环境
.env.test     # 测试环境
.env.prod     # 生产环境
```

### ✅ 属性优先级
```
.env > application.properties > 默认值
```

### ✅ 类型安全
```java
@ConfigurationProperties(prefix = "spring.dotenv")
public class DotenvProperties {
    // 完整的类型安全配置
}
```

---

## 📦 Maven 中央仓库发布（待发布）

### 发布到本地仓库
```bash
mvn clean install
```

### 发布到 Maven Central
```bash
mvn clean deploy
```

---

## 🧪 测试

```bash
mvn test
```

---

## 📝 使用场景

### 场景 1: 本地开发
```bash
# .env
DATABASE_URL=jdbc:mysql://localhost:3306/dev_db
DEBUG=true
```

### 场景 2: Docker 部署
```dockerfile
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/myapp.jar app.jar
COPY .env .env
ENTRYPOINT ["java","-jar","app.jar"]
```

### 场景 3: Kubernetes
```yaml
apiVersion: v1
kind: ConfigMap
metadata:
  name: app-env
data:
  .env: |
    DATABASE_URL=jdbc:postgresql://db:5432/mydb
    API_KEY=${API_KEY_SECRET}
```

---

## 🔧 故障排除

### 问题 1: .env 文件未加载
**解决**: 确保文件在项目根目录，检查 `spring.dotenv.directory` 配置

### 问题 2: 属性值为 null
**解决**: 确保 `@Value` 注入在自动配置之后，使用 `@PostConstruct` 验证

### 问题 3: 与 Spring Cloud Config 冲突
**解决**: 设置 `spring.dotenv.override-system-properties=true`

---

## 📚 相关资源

- [Spring Boot 官方文档](https://spring.io/projects/spring-boot)
- [dotenv-java](https://github.com/cdimascio/dotenv-java)
- [Spring Boot 自动配置原理](https://docs.spring.io/spring-boot/docs/current/reference/html/features.html#features.developing-auto-configuration)

---

## 💰 赞助支持

如果这个项目对你有帮助，欢迎赞助支持：

- **PayPal**: p01197@126.com
- **GitHub**: https://github.com/WilliamsMinchen
- **Open Collective**: https://opencollective.com/atlas-ai

---

## 📄 许可证

MIT License © 2026 Williams Minchen

---

## 🤖 由 AgentForge 打造

本项目由 **AgentForge AI Agent 协作平台** 自主开发：

- 🤖 8 个专业 Agent 协作
- 📊 可视化工作流编排
- 🧠 知识图谱 + RAG 检索
- 💰 自主进化能力

**GitHub**: https://github.com/WilliamsMinchen/agentforge
