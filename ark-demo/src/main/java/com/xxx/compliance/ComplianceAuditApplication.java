package com.xxx.compliance;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//合规审计应用主类
// 该类是应用的入口点，负责启动Spring Boot应用程序
@SpringBootApplication
@MapperScan("com.xxx.compliance.mapper")
public class ComplianceAuditApplication {
    public static void main(String[] args) {
        SpringApplication.run(ComplianceAuditApplication.class, args);
    }
}