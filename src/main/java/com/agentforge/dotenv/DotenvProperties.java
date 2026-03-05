package com.agentforge.dotenv;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Dotenv 配置属性
 */
@ConfigurationProperties(prefix = "spring.dotenv")
public class DotenvProperties {

    /**
     * 是否启用 .env 加载
     */
    private boolean enabled = true;

    /**
     * .env 文件所在目录
     * 默认：当前工作目录
     */
    private String directory = System.getProperty("user.dir");

    /**
     * .env 文件名
     * 默认：.env
     */
    private String filename = ".env";

    /**
     * 如果文件不存在是否忽略
     */
    private boolean ignoreIfMissing = true;

    /**
     * 是否覆盖系统属性
     */
    private boolean overrideSystemProperties = false;

    // Getters and Setters

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public String getDirectory() {
        return directory;
    }

    public void setDirectory(String directory) {
        this.directory = directory;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public boolean isIgnoreIfMissing() {
        return ignoreIfMissing;
    }

    public void setIgnoreIfMissing(boolean ignoreIfMissing) {
        this.ignoreIfMissing = ignoreIfMissing;
    }

    public boolean isOverrideSystemProperties() {
        return overrideSystemProperties;
    }

    public void setOverrideSystemProperties(boolean overrideSystemProperties) {
        this.overrideSystemProperties = overrideSystemProperties;
    }
}
