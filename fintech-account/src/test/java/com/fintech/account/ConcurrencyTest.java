package com.fintech.account;

import cn.hutool.http.HttpUtil;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 本地并发压力测试
 * 模拟 100 个请求同时扣款，看是否会发生超卖
 */
public class ConcurrencyTest {

    // 目标地址
    private static final String URL = "http://localhost:9001/account/debit?accountNo=TEST_001&amount=10";
    // 模拟并发数
    private static final int THREAD_COUNT = 100;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("🚀 开始并发测试...");

        ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT);
        CountDownLatch latch = new CountDownLatch(THREAD_COUNT);

        for (int i = 0; i < THREAD_COUNT; i++) {
            executor.execute(() -> {
                try {
                    // 发送 GET 请求
                    String result = HttpUtil.get(URL);
                    System.out.println("线程-" + Thread.currentThread().getId() + ": " + result);
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await(); // 等待所有线程执行完毕
        executor.shutdown();

        System.out.println("✅ 测试结束！请去数据库检查 balance 字段。");
        System.out.println("预期结果：如果初始 1000，扣 10 * 100 次，余额应为 0 (或因并发失败剩余部分余额，但绝不能为负数)");
    }
}