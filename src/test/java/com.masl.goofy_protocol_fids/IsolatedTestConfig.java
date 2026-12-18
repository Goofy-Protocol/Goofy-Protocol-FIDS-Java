package com.masl.goofy_protocol_fids;

import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.test.util.TestPropertyValues;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.UUID;

@Slf4j
public class IsolatedTestConfig implements ApplicationContextInitializer<ConfigurableApplicationContext> {
    @Override
    public void initialize(@NonNull ConfigurableApplicationContext ctx) {
        String dbName = "mem-" + UUID.randomUUID();
        TestPropertyValues.of("spring.datasource.url=jdbc:h2:mem:" + dbName + ";DB_CLOSE_DELAY=-1").applyTo(ctx);
        log.info("Initialized in-memory H2 database for test: {}", dbName);
    }
}
