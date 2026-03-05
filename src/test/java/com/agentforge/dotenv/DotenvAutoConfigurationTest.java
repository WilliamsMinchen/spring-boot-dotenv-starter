package com.agentforge.dotenv;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Dotenv 自动配置测试
 */
@SpringBootTest
public class DotenvAutoConfigurationTest {

    @Test
    public void contextLoads() {
        // 验证自动配置类已加载
        assertNotNull(new DotenvAutoConfiguration(new DotenvProperties()));
    }

    @Test
    public void testProperties() {
        DotenvProperties props = new DotenvProperties();
        
        assertTrue(props.isEnabled());
        assertEquals(System.getProperty("user.dir"), props.getDirectory());
        assertEquals(".env", props.getFilename());
        assertTrue(props.isIgnoreIfMissing());
        assertFalse(props.isOverrideSystemProperties());
    }

    @Test
    public void testPropertiesCustomization() {
        DotenvProperties props = new DotenvProperties();
        
        props.setEnabled(false);
        props.setDirectory("/custom/path");
        props.setFilename(".env.custom");
        props.setIgnoreIfMissing(false);
        props.setOverrideSystemProperties(true);
        
        assertFalse(props.isEnabled());
        assertEquals("/custom/path", props.getDirectory());
        assertEquals(".env.custom", props.getFilename());
        assertFalse(props.isIgnoreIfMissing());
        assertTrue(props.isOverrideSystemProperties());
    }
}
