package com.fintech;

import lombok.extern.slf4j.Slf4j;

@Slf4j // ✅ 1. 引入日志工具
public class Main {
    public static void main(String[] args) {
        // ✅ 2. 修复 Format strings 问题
        // 不再使用 System.out.printf，改为 log.info
        // 也不需要使用格式化符号，直接打印字符串即可
        log.info("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            // ✅ 3. 修复 Standard outputs 问题
            // 使用 {} 占位符，这是 SLF4J 的标准写法，性能优于字符串拼接 ("i=" + i)
            log.info("i = {}", i);
        }
    }
}