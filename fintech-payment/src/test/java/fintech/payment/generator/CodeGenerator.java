package fintech.payment.generator;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.engine.VelocityTemplateEngine;
import lombok.extern.slf4j.Slf4j; // 1. 引入 Slf4j

import java.util.Collections;
import java.util.Map;

@Slf4j // 2. 使用 Lombok 的日志注解
public class CodeGenerator {

    // 数据库连接配置
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/fintech_db?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai";
    private static final String USERNAME = "root";

    // 3. 安全修正：不要在代码里写死密码，建议从环境变量获取，或者在本地运行配置中传入
    // 如果你只是本地跑，暂时写死也可以，但在提交到 Git 前一定要清除！
    private static final String PASSWORD = System.getenv("DB_PASSWORD") != null ? System.getenv("DB_PASSWORD") : "root";

    private static final String PARENT_PACKAGE = "com.fintech.payment";

    // 4. 逻辑修正：这里应该是 fintech-payment，而不是 fintech-account
    private static final String MODULE_NAME = "fintech-payment";

    public static void main(String[] args) {
        // 获取当前工程路径
        // 注意：如果你是在父工程根目录运行，需要加上模块名；如果是在模块下运行，user.dir 可能已经是模块路径
        String projectPath = System.getProperty("user.dir");

        // 简单的路径判断逻辑，防止路径重复拼接
        if (!projectPath.endsWith(MODULE_NAME)) {
            projectPath += "/" + MODULE_NAME;
        }

        log.info("🚀 准备生成代码，目标路径: {}", projectPath);

        // 这里的 projectPath 需要是 final 或者是 effective final 才能在 lambda 中使用
        String finalProjectPath = projectPath;

        FastAutoGenerator.create(URL, USERNAME, PASSWORD)
                .globalConfig(builder -> {
                    builder.author("Fintech-Arch")
                            .enableSwagger()
                            .outputDir(finalProjectPath + "/src/main/java")
                            .disableOpenDir(); // 生成后不自动打开文件夹
                })
                .packageConfig(builder -> {
                    builder.parent(PARENT_PACKAGE)
                            .moduleName("") // 留空，避免生成 com.fintech.payment.payment 这种重复包名
                            .entity("entity")
                            .service("service")
                            .serviceImpl("service.impl")
                            .mapper("mapper")
                            .xml("mapper.xml")
                            .controller("controller")
                            .pathInfo(Collections.singletonMap(OutputFile.xml, finalProjectPath + "/src/main/resources/mapper"));
                })
                .strategyConfig(builder -> {
                    builder.addInclude(
                                    "payment_order",
                                    "payment_channel"
                            )
                            .addTablePrefix("t_", "tb_") // 设置表前缀过滤

                            // Entity 策略
                            .entityBuilder()
                            .enableLombok()
                            .enableTableFieldAnnotation()
                            .logicDeleteColumnName("deleted")
                            .enableFileOverride() // 5. MyBatis-Plus 新版本(3.5.3+) 建议显式开启覆盖，旧版本可能是 .fileOverride()

                            // Controller 策略
                            .controllerBuilder()
                            .enableRestStyle()
                            .enableFileOverride()

                            // Service 策略
                            .serviceBuilder()
                            .enableFileOverride()

                            // Mapper 策略
                            .mapperBuilder()
                            .enableBaseResultMap()
                            .enableBaseColumnList()
                            .enableFileOverride();
                })
                .templateEngine(new VelocityTemplateEngine())
                .execute();

        log.info("✅ 代码生成完成！请刷新工程目录。");
    }
}