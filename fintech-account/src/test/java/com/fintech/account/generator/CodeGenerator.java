package com.fintech.account.generator;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.engine.VelocityTemplateEngine;

import java.util.Collections;

public class CodeGenerator {

    // 🔴 必须修改：你的数据库密码
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/fintech_db?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root"; // <--- 改成你自己的 MySQL 密码！！

    private static final String PARENT_PACKAGE = "com.fintech.account";

    public static void main(String[] args) {
        // 获取当前模块路径
        String projectPath = System.getProperty("user.dir") + "/fintech-account";
        System.out.println("🚀 生成路径: " + projectPath);

        FastAutoGenerator.create(URL, USERNAME, PASSWORD)
                .globalConfig(builder -> {
                    builder.author("Fintech-Arch")
                            .enableSwagger()
                            .outputDir(projectPath + "/src/main/java")
                            .disableOpenDir();
                })
                .packageConfig(builder -> {
                    builder.parent(PARENT_PACKAGE)
                            .moduleName("") // 留空
                            .entity("entity")
                            .service("service")
                            .serviceImpl("service.impl")
                            .mapper("mapper")
                            .xml("mapper.xml")
                            .controller("controller")
                            .pathInfo(Collections.singletonMap(OutputFile.xml, projectPath + "/src/main/resources/mapper"));
                })
                .strategyConfig(builder -> {
                    builder.addInclude(
                                    "account", "transaction_log", "freeze_log", "payment_order",
                                    "reconciliation_record", "payment_channel", "idempotent_record", "undo_log"
                            )
                            .addTablePrefix("t_", "tb_")
                            .entityBuilder().enableLombok().enableTableFieldAnnotation().logicDeleteColumnName("deleted").fileOverride()
                            .controllerBuilder().enableRestStyle()
                            .mapperBuilder().enableBaseResultMap().enableBaseColumnList();
                })
                .templateEngine(new VelocityTemplateEngine())
                .execute();

        System.out.println("✅ 代码生成完成！请刷新工程目录。");
    }
}