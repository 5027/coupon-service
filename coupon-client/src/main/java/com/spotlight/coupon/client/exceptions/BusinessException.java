package com.spotlight.coupon.client.exceptions;


/**
 * 通用业务异常类
 * <p>
 * 用于封装业务逻辑中出现的、可预期的错误。
 * 继承自 RuntimeException，以便在 Spring 中通过全局异常处理器进行捕获，
 * 避免在业务代码中到处使用 try-catch。
 * </p>
 *
 * @author spotlight
 */
public class BusinessException extends RuntimeException {

    /**
     * 业务错误码，用于前后端交互或系统间通信
     * 例如："E1001", "USER_NOT_FOUND"
     */
    private final String code;

    /**
     * 构造函数
     *
     * @param code    错误码
     * @param message 错误描述信息，会传递给父类 RuntimeException
     */
    public BusinessException(String code, String message) {
        super(message);
        this.code = code;
    }

    /**
     * 构造函数，允许包装另一个异常
     *
     * @param code    错误码
     * @param message 错误描述信息
     * @param cause   原始异常
     */
    public BusinessException(String code, String message, Throwable cause) {
        super(message, cause);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}