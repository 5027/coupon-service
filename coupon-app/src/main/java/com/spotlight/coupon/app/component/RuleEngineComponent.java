package com.spotlight.coupon.app.component;


import com.spotlight.coupon.app.context.ActivityContext;
import lombok.extern.slf4j.Slf4j;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 规则引擎组件，封装了与 Drools 交互的核心逻辑
 */
@Slf4j
@Component
public class RuleEngineComponent {

    @Autowired
    private KieContainer kieContainer; // 由 DroolsConfig 创建并注入的单例 Bean

    /**
     * 执行指定议程组(规则集)的规则
     * @param agendaGroupName 议程组名称, e.g., "COMMON_RULES"
     * @param context 包含所有业务数据的事实对象 (Fact)
     */
    public void execute(String agendaGroupName, ActivityContext context) {
        // KieSession 是非线程安全的，每次请求都必须创建一个新的
        KieSession kieSession = null;
        try {
            // 从 KieContainer 中获取一个新的会话
            // "ksession-rule" 这个名字是在 kmodule.xml 中为 ksession 定义的 name
            // 如果你没有用 kmodule.xml，可以直接用 kieContainer.newKieSession()
            kieSession = kieContainer.newKieSession("ksession-rule");
            log.debug("Starting rule engine execution for agenda group: {}", agendaGroupName);

            // 1. 将包含所有信息的上下文对象作为 Fact 插入到规则引擎的工作内存中
            kieSession.insert(context);

            // 2. 激活指定的议程组，这能确保只有该组的规则会被匹配和执行
            kieSession.getAgenda().getAgendaGroup(agendaGroupName).setFocus();

            // 3. 执行所有匹配的规则，并返回触发的规则数量
            int firedRules = kieSession.fireAllRules();

        } catch (Exception e) {
            log.error("Error executing rules for agenda group: {}", agendaGroupName, e);
            // 根据业务需求决定是否向上抛出异常
            throw new RuntimeException("Rule engine execution failed", e);
        } finally {
            // 4. 必须释放会话资源！
            if (kieSession != null) {
                kieSession.dispose();
                log.debug("KieSession disposed.");
            }
        }
    }

    /**
     * 执行所有规则（不区分议程组）
     * @param context 事实对象
     */
    public void executeAll(ActivityContext context) {
        KieSession kieSession = null;
        try {
            kieSession = kieContainer.newKieSession("ksession-rule");
            kieSession.insert(context);
            int firedRules = kieSession.fireAllRules();
        } finally {
            if (kieSession != null) {
                kieSession.dispose();
            }
        }
    }
}