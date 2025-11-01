package com.spotlight.coupon.config;

import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.builder.KieModule;
import org.kie.api.builder.Message;
import org.kie.api.runtime.KieContainer;
import org.kie.internal.io.ResourceFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;

@Configuration
public class DroolsConfig {

    private static final Logger logger = LoggerFactory.getLogger(DroolsConfig.class);
    private static final String RULES_PATH = "rules/";

    @Bean
    public KieContainer kieContainer() throws IOException {
        KieServices kieServices = KieServices.Factory.get();

        KieFileSystem kieFileSystem = kieServices.newKieFileSystem();

        // 假设你的规则文件都放在 src/main/resources/rules/ 目录下
        // 这里只是一个例子，你需要根据你的实际文件名来加载
        kieFileSystem.write(ResourceFactory.newClassPathResource(RULES_PATH + "new_user_rules.drl"));
        // 如果有其他规则文件，也一并写入
        // kieFileSystem.write(ResourceFactory.newClassPathResource(RULES_PATH + "another_rule.drl"));

        KieBuilder kieBuilder = kieServices.newKieBuilder(kieFileSystem);
        kieBuilder.buildAll(); // 编译所有规则

        // 关键：检查编译结果
        if (kieBuilder.getResults().hasMessages(Message.Level.ERROR)) {
            String errorMessages = kieBuilder.getResults().toString();
            logger.error("Drools rules compilation failed: {}", errorMessages);
            // 抛出一个更具体的异常，而不是让它继续执行并导致后续的空指针或 UnsupportedOperationException
            throw new IllegalStateException("Drools rules compilation failed: " + errorMessages);
        }

        KieModule kieModule = kieBuilder.getKieModule();
        return kieServices.newKieContainer(kieModule.getReleaseId());
    }
}