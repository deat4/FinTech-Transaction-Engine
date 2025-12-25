package com.fintech.payment.controller;

import com.fintech.payment.client.AccountClient;
import com.fintech.payment.entity.PaymentOrder;
import com.fintech.payment.service.IPaymentOrderService;
import io.seata.spring.annotation.GlobalTransactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j; // ✅ 1. 引入 Lombok 日志注解
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@Slf4j // ✅ 2.启用日志功能
@RestController
@RequestMapping("/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final AccountClient accountClient;
    private final IPaymentOrderService paymentOrderService;

    /**
     * 阶段一测试接口：Seata 全局事务回滚测试
     * 浏览器访问 /payment/pay?userId=u1&amount=999 触发回滚
     */
    @GetMapping("/pay")
    @GlobalTransactional
    public String pay(@RequestParam("userId") String userId,
                      @RequestParam("amount") BigDecimal amount) {

        // ✅ 修正: 替换 System.out.println
        log.info("Payment 收到请求: 用户 {} 支付 {}", userId, amount);

        // 1. 远程扣款
        String accountResult = accountClient.debit("TEST_001", amount);

        // 2. 模拟 Payment 服务自身发生异常
        if (amount.compareTo(new BigDecimal("999")) == 0) {
            // ✅ 修正: 替换 RuntimeException 为更具体的异常
            // 这里既然是模拟状态不对，使用 IllegalStateException (非法状态) 或 IllegalArgumentException 更合适
            log.warn("检测到模拟回滚参数，触发异常");
            throw new IllegalStateException("🔥 模拟系统崩溃！触发分布式回滚！");
        }

        return "Payment 流程结束 -> " + accountResult;
    }

    /**
     * 阶段二测试接口：创建订单 (纯数据库操作)
     */
    @GetMapping("/create")
    public String create(@RequestParam("userId") String userId,
                         @RequestParam("amount") BigDecimal amount) {
        try {
            PaymentOrder order = paymentOrderService.createOrder(userId, amount);
            return "订单创建成功! 单号: " + order.getOrderNo() +
                    ", 状态: " + order.getStatus() +
                    " (请去数据库查看 payment_order 表)";
        } catch (Exception e) {
            // ✅ 修正: 替换 e.printStackTrace()，并记录具体的错误堆栈
            log.error("订单创建失败, userId: {}", userId, e);
            return "创建失败: " + e.getMessage();
        }
    }

    /**
     * 阶段二核心接口：发起支付 (状态机 + 策略模式)
     */
    @GetMapping("/payOrder")
    public String payOrder(@RequestParam("orderNo") String orderNo) {
        try {
            return paymentOrderService.pay(orderNo);
        } catch (Exception e) {
            // ✅ 修正: 替换 e.printStackTrace()
            log.error("支付请求处理失败, orderNo: {}", orderNo, e);
            return "支付请求失败: " + e.getMessage();
        }
    }

    /**
     * 模拟支付宝回调
     * URL: /payment/callback?orderNo=PAY_xxxx
     */
    @GetMapping("/callback")
    public String callback(@RequestParam("orderNo") String orderNo) {
        try {
            return paymentOrderService.processCallback(orderNo);
        } catch (Exception e) {
            // ✅ 修正: 替换 e.printStackTrace()
            log.error("回调处理失败, orderNo: {}", orderNo, e);
            return "回调处理失败: " + e.getMessage();
        }
    }
}