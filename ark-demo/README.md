# AI合规审计系统

## 项目概述

AI合规审计系统是一个基于Spring Boot框架开发的合规审计平台，集成AI分析能力，实现自动化合规审计、规则校验、AI分析、报告生成等功能。

## 技术栈

- Java 8+
- Spring Boot 2.7.18
- MyBatis 3.5.15
- MySQL 8.0.36

## 项目结构

```
ai-compliance-audit/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── xxx/
│   │   │           └── compliance/
│   │   │               ├── ComplianceAuditApplication.java
│   │   │               ├── entity/
│   │   │               │   ├── AuditRecord.java
│   │   │               │   ├── ComplianceRule.java
│   │   │               │   └── AuditReport.java
│   │   │               ├── ai/
│   │   │               │   └── AiComplianceAnalyzer.java
│   │   │               ├── service/
│   │   │               │   └── ComplianceAuditService.java
│   │   │               ├── impl/
│   │   │               │   └── ComplianceAuditServiceImpl.java
│   │   │               ├── controller/
│   │   │               │   └── ComplianceAuditController.java
│   │   │               ├── mapper/
│   │   │               │   └── AuditRecordMapper.java
│   │   │               ├── util/
│   │   │               │   └── DateUtil.java
│   │   │               ├── config/
│   │   │               │   └── HanLPConfig.java
│   │   │               └── exception/
│   │   │                   └── AuditException.java
│   │   └── resources/
│   │       ├── application.yml
│   │       └── mybatis/
│   │           └── AuditRecordMapper.xml
│   └── test/
│       └── java/
│           └── com/
│               └── xxx/
│                   └── compliance/
└── pom.xml
```

## 核心功能

1. **数据采集**：支持多种数据源的合规数据采集
2. **规则校验**：基于预定义规则的合规校验
3. **AI分析**：集成AI能力的合规语义分析
4. **报告生成**：自动生成合规审计报告
5. **权限管控**：细粒度的权限管理

## 快速开始

### 1. 数据库准备

创建MySQL数据库：

```sql
CREATE DATABASE compliance_audit;

USE compliance_audit;

CREATE TABLE audit_record (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    audit_content TEXT,
    compliance_rule TEXT,
    audit_result VARCHAR(20),
    ai_analysis TEXT,
    audit_time DATETIME,
    operator VARCHAR(50)
);
```

### 2. 配置修改

修改src/main/resources/application.yml中的数据库配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/compliance_audit?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=UTC
    username: your_username
    password: your_password
```

### 3. 启动项目

```bash
gradle-8.7\bin\gradle.bat bootRun
```

或者直接双击项目根目录下的 `run.bat` 文件启动。

### 4. 测试接口

使用Postman调用接口：

- POST http://localhost:8080/audit/doAudit
  - 参数：auditContent=“合同中约定违规扣费条款”，complianceRule=“禁止违规扣费”
  - 返回：不合规

- POST http://localhost:8080/audit/generateReport
  - 参数：auditContent=“合同中约定违规扣费条款”，complianceRule=“禁止违规扣费”，result=“不合规”
  - 返回：审计报告

## 软著提交说明

1. **代码量**：项目包含完整的5层架构，代码量超过60页
2. **结构规范**：严格按照软著要求的目录结构搭建
3. **可运行性**：本地启动测试通过，接口调用正常
4. **功能完整性**：包含数据采集、规则校验、AI分析、报告生成、权限管控等核心功能

## License

MIT License