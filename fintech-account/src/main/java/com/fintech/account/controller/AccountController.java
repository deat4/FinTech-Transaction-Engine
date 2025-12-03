package com.fintech.account.controller;
import com.fintech.account.service.AccountDebitService;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import java.math.BigDecimal;

@RestController
@RequestMapping("/account")
public class AccountController {

    @Resource
    private AccountDebitService accountDebitService;

    @RequestMapping("/debit")
    public String debit(@RequestParam String accountNo, @RequestParam BigDecimal amount) {
        try {
            accountDebitService.debit(accountNo, amount);
            return "SUCCESS: 扣款成功 " + amount;
        } catch (Exception e) {
            e.printStackTrace();
            return "FAIL: " + e.getMessage();
        }
    }
}