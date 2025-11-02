package com.example.englishapp.util;

import java.util.function.Supplier;

public class RetryUtil {
    /**
     * 带异常重试的工具方法
     *
     * @param supplier       执行逻辑的供应商
     * @param maxRetries     最大重试次数
     * @param exceptionClass 需要捕获的异常类型
     * @param <T>            返回值类型
     * @param <E>            异常类型
     * @return 执行结果
     */
    public static <T, E extends Exception> T retryWithException(Supplier<T> supplier, int maxRetries, Class<E> exceptionClass) {
        int retryCount = 0;
        while (true) {
            try {
                // 执行核心逻辑并返回结果
                return supplier.get();
            } catch (Exception e) {
                // 检查是否是目标异常类型
                if (exceptionClass.isInstance(e) && retryCount < maxRetries) {
                    retryCount++;
                    // 可以添加日志记录重试信息
                    // log.info("第{}次重试，原因：{}", retryCount, e.getMessage());
                } else {
                    // 非目标异常或达到最大重试次数，抛出异常
                    throw e;
                }
            }
        }
    }
}
