package com.spotlight.coupon.config;


import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.builder.Message;
import org.kie.api.builder.Results;
import org.kie.api.runtime.KieContainer;
import org.kie.internal.io.ResourceFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;

import java.io.IOException;

/**
 * Drools 规则引擎配置 (编程式)
 *
 * @author yourcompany
 */
@Configuration
public class DroolsConfig {

    // 指定规则文件存放的路径
    private static final String RULES_PATH = "rules/";

    @Bean
    public KieContainer kieContainer() throws IOException {
        KieServices kieServices = KieServices.Factory.get();
        KieFileSystem kieFileSystem = kieServices.newKieFileSystem();

        // 1. 扫描并加载所有规则文件
        ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        // 使用 "classpath*:" 来确保能扫描到所有jar包中的规则文件
        Resource[] resources = resolver.getResources("classpath*:" + RULES_PATH + "**/*.drl");

        if (resources.length == 0) {
            // 如果没有找到任何规则文件，可以抛出异常或打印警告
            // throw new IOException("No rule files found in " + RULES_PATH);
            System.out.println("WARN: No Drools rule files found in path: " + RULES_PATH);
        }

        for (Resource resource : resources) {
            // 将规则文件写入 KieFileSystem
            // resource.getURL().getPath() 会给出文件在系统中的一个路径，但为了唯一性，我们使用 Drools 的虚拟路径
            String drlPath = "src/main/resources/" + RULES_PATH + resource.getFilename();
            kieFileSystem.write(ResourceFactory.newClassPathResource(RULES_PATH + resource.getFilename(), "UTF-8"));
        }

        // 2. 构建 KieBuilder
        KieBuilder kieBuilder = kieServices.newKieBuilder(kieFileSystem);
        kieBuilder.buildAll();

        // 3. 检查编译结果 (非常重要！)
        Results results = kieBuilder.getResults();
        if (results.hasMessages(Message.Level.ERROR)) {
            System.err.println(results.getMessages());
            throw new IllegalStateException("### Found errors in Drools rule files, halting application startup. ###");
        }

        // 4. 创建 KieContainer
        return kieServices.newKieContainer(kieServices.getRepository().getDefaultReleaseId());
    }
}