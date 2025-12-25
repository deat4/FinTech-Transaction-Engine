package com.fintech.payment.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.math.BigDecimal;

/**
 * name = "fintech-account-service" 必须与 Account 服务的 spring.application.name 一致
 */
@FeignClient(name = "fintech-account-service")
public interface AccountClient {

    // 这里的方法签名必须与 AccountController 里的定义匹配
    // 虽然 AccountController 用的是 RequestMapping，但在 Feign 里建议明确指定 POST
    @PostMapping("/account/debit")
    String debit(@RequestParam("accountNo") String accountNo,
                 @RequestParam("amount") BigDecimal amount);
}