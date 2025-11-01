package com.spotlight.coupon.app.component;

import org.kie.api.runtime.Globals;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.function.Consumer;

@Component
public class RuleEngineComponent {

    @Autowired
    private KieContainer kieContainer;

    /**
     * 执行规则引擎
     *
     * @param agendaGroup       要激活的议程组
     * @param fact              要插入的事实对象
     * @param sessionConfigurer 一个 Consumer，用于在执行规则前对 KieSession 进行额外配置（如设置全局变量）
     */
    public void execute(String agendaGroup, Object fact, Consumer<KieSession> sessionConfigurer) {
        KieSession kieSession = kieContainer.newKieSession();
        try {
            // 激活指定的议程组
            kieSession.getAgenda().getAgendaGroup(agendaGroup).setFocus();

            // ✨【关键修改】✨: 在 KieSession 上执行配置，而不是在 Globals 上
            if (sessionConfigurer != null) {
                sessionConfigurer.accept(kieSession);
            }

            // 插入事实
            kieSession.insert(fact);

            // 执行规则
            kieSession.fireAllRules();
        } finally {
            kieSession.dispose();
        }
    }

    /**
     * 重载一个不带 sessionConfigurer 的版本，方便调用
     */
    public void execute(String agendaGroup, Object fact) {
        this.execute(agendaGroup, fact, null);
    }
}