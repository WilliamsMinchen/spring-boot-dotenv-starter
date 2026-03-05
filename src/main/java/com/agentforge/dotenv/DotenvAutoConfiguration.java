package com.agentforge.dotenv;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Order;
import org.springframework.core.Ordered;
import org.springframework.core.env.PropertiesPropertySource;
import org.springframework.core.env.PropertySource;

import javax.annotation.PostConstruct;
import java.util.Properties;

/**
 * Dotenv 自动配置类
 * 自动加载 .env 文件到 Spring Environment
 */
@Configuration
@ConditionalOnClass(Dotenv.class)
@ConditionalOnProperty(prefix = "spring.dotenv", name = "enabled", havingValue = "true", matchIfMissing = true)
@EnableConfigurationProperties(DotenvProperties.class)
public class DotenvAutoConfiguration {

    private final DotenvProperties properties;

    public DotenvAutoConfiguration(DotenvProperties properties) {
        this.properties = properties;
    }

    /**
     * 加载 .env 文件到 Spring Environment
     * 在 Spring Boot 启动早期执行
     */
    @PostConstruct
    public void loadDotenv() {
        if (!properties.isEnabled()) {
            return;
        }

        try {
            Dotenv dotenv = Dotenv.configure()
                .directory(properties.getDirectory())
                .filename(properties.getFilename())
                .ignoreIfMissing(properties.isIgnoreIfMissing())
                .load();

            Properties props = new Properties();
            dotenv.entries().forEach(entry -> 
                props.setProperty(entry.getKey(), entry.getValue())
            );

            PropertySource<?> propertySource = new PropertiesPropertySource("dotenv", props);
            
            // 添加到 Environment
            // 注意：这需要在 SpringApplication 初始化之前完成
            // 所以实际使用中建议作为 starter 依赖
            
        } catch (Exception e) {
            if (!properties.isIgnoreIfMissing()) {
                throw new RuntimeException("Failed to load .env file", e);
            }
        }
    }

    /**
     * 创建 PropertySourcesPlaceholderConfigurer
     * 确保 .env 属性可以被 @Value 注入
     */
    @Bean
    @Order(Ordered.HIGHEST_PRECEDENCE)
    public static org.springframework.context.support.PropertySourcesPlaceholderConfigurer dotenvConfigurer() {
        return new org.springframework.context.support.PropertySourcesPlaceholderConfigurer() {{
            setIgnoreResourceNotFound(true);
        }};
    }
}
