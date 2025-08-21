package com.project.Telecom;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:testdb",
    "spring.datasource.driver-class-name=org.h2.Driver",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
public class TelecomApplicationTests {

    @Test
    void contextLoads() {
        // Test that the application context loads successfully
    }

    @Test
    void securityConfigurationLoads() {
        // Test that security configuration is loaded
    }
}
