package com.spotlight.coupon.app.handler;

import com.spotlight.coupon.app.context.ActivityContext;
import com.spotlight.coupon.client.facade.ActivityRequest;
import com.spotlight.coupon.client.facade.ActivityResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public abstract class AbstractActivityHandler<T extends ActivityRequest, R extends ActivityResponse>
        implements IActivityHandler<T, R> {

    @Override
    public R execute(T request) {
        // 1. 准备数据 (由子类实现)
        ActivityContext context = prepareContext(request);

        // 2. 通用前置校验
        commonPreCheck(context);

        // 3. 子类特有的校验
        customCheck(context);

        // 4. 执行核心业务 (由子类实现)
        doBiz(context);

        // 5. 通用后置处理
        afterProcess(context);

        // 6. 构建响应 (由子类实现)
        return buildResponse(context);
    }

    protected void commonPreCheck(ActivityContext context) {
        // 执行通用规则，如活动时间、状态、黑名单等

    }

    protected void afterProcess(ActivityContext context) {

    }

    // --- 留给子类实现的模板方法 ---
    protected abstract ActivityContext prepareContext(T request);
    protected abstract void customCheck(ActivityContext context);
    protected abstract void doBiz(ActivityContext context);
    protected abstract R buildResponse(ActivityContext context);
}
