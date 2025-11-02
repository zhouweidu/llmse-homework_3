# Web 版AI 旅行规划师

## 项目介绍

Web版AI旅行规划师是一个基于Spring Boot开发的智能旅行规划应用，结合AI技术为用户提供个性化的旅行计划和日程安排。用户可以通过简单的语音或文本描述，快速生成符合自己需求的旅行方案，包括目的地、预算、天数、人数等信息，并自动规划详细的每日行程。可参考仓库中的**项目演示视频**。

## 核心功能

1. **用户认证系统**：支持用户注册、登录，基于Sa-Token实现权限管理
2. **旅行需求管理**：用户可以创建、查看和管理个人旅行需求
3. **AI智能生成**：
   - AI生成旅行计划（基于用户语音或文本描述）
   - AI自动创建详细日程安排
4. **日程管理**：支持查看和管理旅行日程，包括景点、餐厅、交通等信息
5. **地图可视化**：前端集成地图展示行程地点分布

## 技术栈

### 后端技术
- **框架**：Spring Boot 2.7.17
- **ORM框架**：MyBatis-Plus 3.5.5
- **数据库**：H2 内存数据库
- **安全认证**：Sa-Token 1.37.0
- **AI集成**：腾讯混元大模型API
- **工具库**：
  - Hutool 5.8.24

### 前端技术
- HTML/CSS/JavaScript
- 高德地图API

## 项目结构

```
src/main/java/com/example/englishapp/
├── EnglishAPPApplication.java      # 应用启动类
├── common/                        # 公共组件
├── component/                     # 自定义组件
├── config/                        # 配置类
├── controller/                    # 控制器
├── domain/                        # 数据模型
│   ├── dto/                       # 数据传输对象
│   ├── po/                        # 持久化对象
│   ├── query/                     # 查询对象
│   ├── req/                       # 请求对象
│   └── vo/                        # 响应对象
├── exception/                     # 异常处理
├── mapper/                        # Mapper接口
├── service/                       # 服务层
│   └── impl/                      # 服务实现
└── util/                          # 工具类
```

## Docker 部署

项目提供了Dockerfile，支持容器化部署：

```bash
docker build -t ai-travel-planner .
docker run -p 8080:8080 ai-travel-planner
```

## 注意事项

1. 使用前需配置有效的腾讯混元大模型API密钥
2. 项目使用H2内存数据库，重启后数据会丢失。生产环境建议配置持久化数据库
3. 前端页面依赖高德地图API，需确保网络环境可访问

## 开发指南

### 代码规范
- 遵循Spring Boot最佳实践
- 使用Lombok简化代码
- 异常处理统一通过`GlobalExceptionHandler`处理

### 调试技巧
- 开发环境启用了spring-boot-devtools，支持热重载
- 可通过H2控制台查看数据库：`http://localhost:8080/h2-console`

## 许可证

[MIT License](LICENSE)