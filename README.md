# AI合规审计系统 (AI Compliance Audit System)

## 1. 项目概述

AI合规审计系统是一款基于人工智能技术的企业级合规审计与智能问答平台，旨在为企业提供高效、准确的合规性分析和智能问答服务。系统集成了先进的大语言模型，能够对企业内部文档、流程和操作进行合规性评估，并通过智能问答形式为用户提供即时的合规建议和解决方案。

### 1.1 项目背景

在当今复杂多变的 regulatory environment 下，企业面临着越来越严格的合规要求。传统的人工合规审计方式存在效率低下、成本高昂、主观性强等问题。随着人工智能技术的快速发展，利用大语言模型进行合规审计成为可能。本项目旨在构建一个智能化的合规审计系统，帮助企业降低合规风险，提高审计效率。

### 1.2 项目目标

- 提供智能化的合规性分析和评估功能
- 构建企业级智能问答平台，支持多模型切换
- 实现用户认证与授权管理
- 建立完整的对话记录与管理系统
- 提供直观友好的用户界面

## 2. 技术架构

### 2.1 系统架构

AI合规审计系统采用前后端分离的微服务架构，主要由以下组件组成：

1. **前端层**：基于React的单页应用，负责用户界面展示和交互
2. **后端API层**：基于Spring Boot的RESTful API，处理前端请求
3. **业务逻辑层**：实现核心业务逻辑，包括用户管理、对话管理和AI分析
4. **数据持久层**：基于MyBatis和H2数据库，负责数据存储和访问
5. **AI服务层**：集成第三方AI模型API，提供智能分析和问答服务

### 2.2 技术栈

| 类别 | 技术/框架 | 版本 | 用途 |
|------|----------|------|------|
| 前端 | React | 19.2.0 | 用户界面构建 |
| 前端 | React Router | 7.12.0 | 页面路由管理 |
| 前端 | Vite | 7.2.5 | 前端构建工具 |
| 后端 | Spring Boot | 3.x | 后端服务框架 |
| 后端 | MyBatis | 3.x | ORM框架 |
| 后端 | H2 Database | 2.2.220 | 嵌入式数据库 |
| 后端 | Gradle | 8.7 | 构建工具 |
| AI集成 | 火山引擎Ark | - | 大语言模型服务 |

## 3. 核心功能

### 3.1 用户管理系统

- **用户注册与登录**：支持新用户注册和现有用户登录，包含密码验证和会话管理
- **用户角色管理**：实现管理员和普通用户的角色区分，管理员可查看和管理所有用户
- **会话管理**：基于Cookie的会话跟踪，确保用户身份安全验证

### 3.2 智能问答系统

- **多模型支持**：集成多个AI模型，包括Lite版（快速问答）和Pro版（深度审计）
- **实时问答**：用户可通过聊天界面实时与AI进行交互，获取合规建议和解决方案
- **模型切换**：用户可根据需求选择不同的AI模型，以平衡响应速度和分析深度

### 3.3 对话管理系统

- **对话记录存储**：自动保存用户与AI的对话记录到数据库
- **历史对话查看**：用户可查看历史对话记录，方便追溯和参考
- **对话统计**：提供对话数量、消息数量等统计信息

### 3.4 系统设置

- **主题设置**：支持深色和浅色主题切换，提升用户体验
- **管理员设置**：管理员可查看和管理系统用户，确保系统安全

## 4. 系统设计

### 4.1 数据库设计

#### 4.1.1 用户表 (`t_user`)

| 字段名 | 数据类型 | 约束 | 描述 |
|--------|----------|------|------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | 用户ID |
| username | VARCHAR(100) | UNIQUE, NOT NULL | 用户名 |
| password | VARCHAR(255) | NOT NULL | 密码 |
| email | VARCHAR(255) | - | 邮箱 |
| phone | VARCHAR(20) | - | 电话 |
| role | VARCHAR(20) | NOT NULL, DEFAULT 'user' | 用户角色 |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | 创建时间 |
| updated_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP | 更新时间 |

#### 4.1.2 对话记录表 (`t_chat_record`)

| 字段名 | 数据类型 | 约束 | 描述 |
|--------|----------|------|------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | 记录ID |
| user_id | BIGINT | NOT NULL, FOREIGN KEY | 用户ID |
| question | TEXT | - | 用户问题 |
| chat_type | VARCHAR(255) | - | 对话类型 |
| answer | TEXT | - | AI回答 |
| ai_analysis | TEXT | - | AI分析结果 |
| used_model_label | VARCHAR(255) | - | 使用的模型标签 |
| chat_time | DATETIME | DEFAULT CURRENT_TIMESTAMP | 对话时间 |
| operator | VARCHAR(50) | - | 操作人 |

### 4.2 前端设计

#### 4.2.1 页面结构

- **登录/注册页面**：用户身份验证入口
- **聊天主页面**：智能问答交互界面，包含历史对话和当前会话
- **设置页面**：用户偏好设置和系统管理
- **详情页面**：对话详情查看

#### 4.2.2 组件设计

- **ChatList**：聊天列表组件，展示历史对话和当前会话
- **Settings**：设置组件，提供主题切换和用户管理
- **Dashboard**：仪表盘组件，展示系统统计信息
- **Detail**：对话详情组件，展示完整对话内容

### 4.3 后端设计

#### 4.3.1 控制器设计

- **UserController**：处理用户注册、登录、登出等用户管理相关请求
- **AiChatController**：处理AI聊天请求，调用AI模型获取回答
- **ChatController**：处理对话记录的查询、删除等操作
- **SystemSettingsController**：处理系统设置相关请求

#### 4.3.2 服务层设计

- **UserService**：实现用户管理相关业务逻辑
- **AiModelConfigService**：管理AI模型配置
- **SystemSettingsService**：管理系统设置

#### 4.3.3 AI分析器设计

- **AiComplianceAnalyzer**：核心AI分析组件，负责调用大语言模型进行合规性分析和问答

## 5. 系统流程

### 5.1 用户登录流程

1. 用户访问系统登录页面
2. 输入用户名和密码
3. 系统验证用户身份
4. 生成会话ID并存储用户信息
5. 设置Cookie并跳转至聊天主页面

### 5.2 智能问答流程

1. 用户在聊天界面输入问题
2. 前端发送问题至后端API
3. 后端调用AI分析器处理问题
4. AI分析器调用配置的模型API获取回答
5. 后端保存对话记录到数据库
6. 后端返回AI回答至前端
7. 前端展示AI回答给用户

### 5.3 模型切换流程

1. 用户在聊天界面选择不同的AI模型
2. 前端记录用户选择的模型
3. 当用户发送新问题时，前端将模型ID一并发送至后端
4. 后端根据模型ID调用对应的AI模型

## 6. 安装与部署

### 6.1 系统要求

#### 6.1.1 前端要求

- Node.js 18.0+ 
- npm 9.0+ 
- 现代浏览器（Chrome、Firefox、Safari、Edge）

#### 6.1.2 后端要求

- JDK 17+ 
- Gradle 8.0+ 
- H2 Database (嵌入式)

### 6.2 安装步骤

#### 6.2.1 前端安装

1. 进入前端目录
   ```bash
   cd ark-frontend
   ```

2. 安装依赖
   ```bash
   npm install
   ```

3. 构建前端项目
   ```bash
   npm run build
   ```

#### 6.2.2 后端安装

1. 进入后端目录
   ```bash
   cd ark-demo
   ```

2. 构建后端项目
   ```bash
   ./gradlew build
   ```

3. 启动后端服务
   ```bash
   ./gradlew bootRun
   ```

### 6.3 配置说明

#### 6.3.1 前端配置

- **API基础URL**：在`src/services/api.js`中配置后端API地址
- **模型配置**：在`src/pages/ChatList.jsx`中配置可用的AI模型

#### 6.3.2 后端配置

- **数据库配置**：在`src/main/resources/application.yml`中配置数据库连接信息
- **AI模型配置**：在`AiComplianceAnalyzer.java`中配置AI模型API地址和密钥

## 7. 使用指南

### 7.1 用户注册与登录

1. 访问系统首页，点击"注册"按钮
2. 填写用户名、密码、邮箱和电话信息
3. 点击"注册"完成用户注册
4. 使用注册的用户名和密码登录系统

### 7.2 智能问答

1. 登录系统后，进入聊天主页面
2. 在输入框中输入您的问题
3. 选择合适的AI模型（可选）
4. 按Enter键发送问题
5. 等待AI回答并查看结果

### 7.3 查看历史对话

1. 登录系统后，进入聊天主页面
2. 页面上方会显示历史对话记录
3. 滚动查看历史对话内容

### 7.4 系统设置

1. 登录系统后，点击导航栏中的"设置"按钮
2. 在个人设置中选择喜欢的主题
3. 管理员用户可以查看和管理系统用户

## 8. API文档

### 8.1 用户管理API

#### 8.1.1 登录

- **URL**: `/user/login`
- **Method**: POST
- **Parameters**:
  - `username`: 用户名
  - `password`: 密码
- **Response**:
  ```json
  {
    "success": true,
    "user": {
      "id": 1,
      "username": "admin",
      "role": "admin"
    }
  }
  ```

#### 8.1.2 注册

- **URL**: `/user/register`
- **Method**: POST
- **Parameters**:
  - `username`: 用户名
  - `password`: 密码
  - `email`: 邮箱
  - `phone`: 电话
- **Response**:
  ```json
  {
    "success": true,
    "message": "注册成功"
  }
  ```

#### 8.1.3 获取当前用户信息

- **URL**: `/user/current`
- **Method**: GET
- **Response**:
  ```json
  {
    "success": true,
    "user": {
      "id": 1,
      "username": "admin",
      "role": "admin"
    }
  }
  ```

### 8.2 AI聊天API

#### 8.2.1 发送AI消息

- **URL**: `/ai/chat`
- **Method**: POST
- **Parameters**:
  - `message`: 聊天消息
  - `modelId`: 模型ID（可选）
- **Response**:
  ```
  AI回答内容
  ```

### 8.3 对话管理API

#### 8.3.1 获取对话记录

- **URL**: `/chat/records`
- **Method**: GET
- **Response**:
  ```json
  [
    {
      "id": 1,
      "question": "什么是深度学习",
      "answer": "深度学习是机器学习的一个分支...",
      "chatTime": "2026-01-29 10:00:00"
    }
  ]
  ```

#### 8.3.2 删除对话记录

- **URL**: `/chat/records/{id}`
- **Method**: DELETE
- **Response**:
  ```json
  {
    "status": "success",
    "message": "删除成功"
  }
  ```

## 9. 项目结构

### 9.1 前端项目结构

```
ark-frontend/
├── src/
│   ├── pages/
│   │   ├── ChatList.jsx        # 聊天列表组件
│   │   ├── Dashboard.jsx        # 仪表盘组件
│   │   ├── Detail.jsx           # 对话详情组件
│   │   └── Settings.jsx         # 设置组件
│   ├── services/
│   │   └── api.js               # API调用服务
│   ├── App.jsx                  # 应用主组件
│   ├── main.jsx                 # 应用入口
│   └── App.css                  # 应用样式
├── package.json                 # 前端依赖配置
└── vite.config.js               # Vite配置
```

### 9.2 后端项目结构

```
ark-demo/
├── src/
│   ├── main/
│   │   ├── java/com/xxx/compliance/
│   │   │   ├── ai/
│   │   │   │   └── AiComplianceAnalyzer.java  # AI分析器
│   │   │   ├── config/
│   │   │   │   └── CorsConfig.java            # CORS配置
│   │   │   ├── controller/
│   │   │   │   ├── AiChatController.java      # AI聊天控制器
│   │   │   │   ├── ChatController.java        # 对话控制器
│   │   │   │   ├── SystemSettingsController.java  # 系统设置控制器
│   │   │   │   └── UserController.java        # 用户控制器
│   │   │   ├── entity/
│   │   │   │   ├── ChatRecord.java            # 对话记录实体
│   │   │   │   ├── SystemSettings.java        # 系统设置实体
│   │   │   │   └── User.java                  # 用户实体
│   │   │   ├── mapper/
│   │   │   │   ├── ChatRecordMapper.java      # 对话记录映射
│   │   │   │   └── UserMapper.java            # 用户映射
│   │   │   ├── service/
│   │   │   │   ├── impl/
│   │   │   │   │   └── UserServiceImpl.java   # 用户服务实现
│   │   │   │   └── UserService.java           # 用户服务接口
│   │   │   ├── util/
│   │   │   │   └── UserSessionUtil.java       # 用户会话工具
│   │   │   └── ComplianceAuditApplication.java  # 应用入口
│   │   └── resources/
│   │       ├── mapper/
│   │       │   ├── ChatRecordMapper.xml       # 对话记录SQL映射
│   │       │   └── UserMapper.xml             # 用户SQL映射
│   │       ├── application.yml                # 应用配置
│   │       ├── data.sql                       # 数据初始化脚本
│   │       └── schema.sql                     # 数据库 schema 脚本
├── build.gradle                    # Gradle构建配置
└── gradlew                         # Gradle包装器
```

## 10. 技术栈

### 10.1 前端技术

| 技术 | 版本 | 用途 |
|------|------|------|
| React | 19.2.0 | 前端框架 |
| React Router | 7.12.0 | 路由管理 |
| Vite | 7.2.5 | 构建工具 |
| ESLint | 9.39.1 | 代码质量检查 |

### 10.2 后端技术

| 技术 | 版本 | 用途 |
|------|------|------|
| Spring Boot | 3.x | 后端框架 |
| MyBatis | 3.x | ORM框架 |
| H2 Database | 2.2.220 | 嵌入式数据库 |
| Gradle | 8.7 | 构建工具 |

### 10.3 AI技术

| 技术 | 用途 |
|------|------|
| 火山引擎Ark | 大语言模型服务 |
| 多模型支持 | 提供不同性能和精度的模型选择 |

## 11. 核心功能模块

### 11.1 AI合规分析模块

AI合规分析模块是系统的核心功能，由`AiComplianceAnalyzer`类实现。该模块负责调用大语言模型对用户输入进行分析和处理，返回合规建议和解决方案。

**主要功能**：
- 支持多种AI模型的调用
- 实现不同模型间的切换
- 处理API请求和响应
- 解析和格式化AI回答

**核心方法**：
- `analyzeChatCustom`: 自定义AI聊天问答入口
- `analyzeContent`: 深度分析入口
- `callRemoteChatApi`: 核心API调用方法

### 11.2 用户认证与授权模块

用户认证与授权模块由`UserController`和`UserSessionUtil`实现，负责用户身份验证和会话管理。

**主要功能**：
- 用户注册和登录
- 会话管理和Cookie设置
- 用户角色验证
- 管理员权限控制

**核心方法**：
- `login`: 用户登录
- `register`: 用户注册
- `getCurrentUser`: 获取当前用户信息
- `isAdmin`: 验证管理员权限

### 11.3 对话管理模块

对话管理模块由`ChatController`和`ChatRecordMapper`实现，负责对话记录的存储、查询和删除。

**主要功能**：
- 保存对话记录
- 查询历史对话
- 删除对话记录
- 统计对话信息

**核心方法**：
- `getChatRecords`: 获取对话记录
- `deleteChatRecord`: 删除对话记录
- `getChatStats`: 获取对话统计信息

### 11.4 前端交互模块

前端交互模块由多个React组件实现，负责用户界面展示和交互。

**主要功能**：
- 聊天界面展示
- 历史对话管理
- 模型选择
- 主题切换
- 用户管理

**核心组件**：
- `ChatList`: 聊天列表组件
- `Settings`: 设置组件
- `Dashboard`: 仪表盘组件
- `Detail`: 对话详情组件

## 12. 安全考虑

### 12.1 用户认证与授权

- 实现基于会话ID的用户认证机制
- 密码存储安全（使用加密算法）
- 角色-based访问控制
- 会话过期管理

### 12.2 API安全

- 实现CORS配置，限制跨域访问
- 输入验证和消毒，防止SQL注入和XSS攻击
- API请求频率限制

### 12.3 数据安全

- 敏感数据加密存储
- 数据访问权限控制
- 定期数据备份

## 13. 性能优化

### 13.1 前端优化

- 使用React.memo和useCallback减少不必要的渲染
- 实现虚拟滚动，优化长列表性能
- 图片和资源懒加载
- 代码分割和按需加载

### 13.2 后端优化

- 使用连接池优化数据库访问
- 实现缓存机制，减少重复计算
- 异步处理耗时操作
- 优化API响应时间

### 13.3 AI模型调用优化

- 实现模型选择机制，根据需求选择合适的模型
- 优化API调用参数，提高响应速度
- 实现请求重试机制，提高可靠性

## 14. 测试策略

### 14.1 单元测试

- 对核心功能模块进行单元测试
- 使用JUnit和Mockito进行测试
- 确保代码覆盖率达到80%以上

### 14.2 集成测试

- 测试前后端集成
- 测试API接口功能
- 测试数据库操作

### 14.3 性能测试

- 测试系统响应时间
- 测试并发处理能力
- 测试大数据量处理能力

## 15. 部署方案

### 15.1 开发环境部署

- 本地开发服务器
- 嵌入式H2数据库
- 热重载支持

### 15.2 生产环境部署

- 容器化部署（Docker）
- 数据库独立部署
- 负载均衡配置
- 监控和告警系统

## 16. 未来规划

### 16.1 功能增强

- 支持更多AI模型集成
- 实现对话分类和标签管理
- 添加文件上传和分析功能
- 开发移动端应用

### 16.2 性能优化

- 实现AI模型的本地部署
- 优化数据库查询性能
- 实现缓存机制

### 16.3 安全增强

- 实现多因素认证
- 增强数据加密
- 完善审计日志

### 16.4 生态系统

- 开发API文档和SDK
- 构建插件系统
- 建立开发者社区

## 17. 总结

AI合规审计系统是一款功能完整、架构清晰的企业级合规审计与智能问答平台。系统集成了先进的大语言模型，能够为企业提供高效、准确的合规性分析和智能问答服务。

**核心优势**：
- 多模型支持：集成多个AI模型，满足不同场景需求
- 完整的用户管理：实现用户注册、登录和权限控制
- 强大的对话管理：自动保存和管理对话记录
- 友好的用户界面：支持主题切换和直观的交互方式
- 可扩展性：模块化设计，便于后续功能扩展

**应用场景**：
- 企业合规审计和风险评估
- 内部政策和流程咨询
- 员工培训和教育
- 客户服务和支持

AI合规审计系统不仅是一款实用的企业工具，也是人工智能技术在合规领域应用的典范。通过不断的优化和扩展，系统将为企业合规管理提供更加智能、高效的解决方案。

---

**项目名称**：AI合规审计系统 (AI Compliance Audit System)
**版本**：1.0.0
**开发团队**：
- 朱子钦
**版权所有**：朱子钦
**联系邮箱**：220511644@qq.com
**官网**：
