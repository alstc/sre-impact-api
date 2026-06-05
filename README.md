# SRE Impact API

[![Java Version](https://img.shields.io/badge/Java-17-blue)](https://openjdk.org/projects/jdk/17/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-green)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-blue)](https://www.postgresql.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Build Status](https://img.shields.io/badge/build-passing-brightgreen)](https://github.com/example/sre-impact-api)

SRE 团队专用的事件影响计算与复盘追踪 API 服务。用于管理服务组件、追踪事件时间线、映射客户影响、计算事件影响范围和复盘优先级。

## ✨ 功能特性

- **服务组件管理** - 管理服务组件及其依赖关系，支持多级组件架构
- **状态事件追踪** - 追踪事件从发生到解决的完整生命周期，支持状态流转
- **影响映射管理** - 映射服务组件到客户段和功能模块，精确评估影响范围
- **影响分数计算** - 基于组件等级、持续时间、客户段数量、高峰/维护窗口自动计算影响分数
- **维护窗口管理** - 管理计划性维护时段，降低维护期间事件的影响评估
- **复盘动作追踪** - 追踪复盘动作的执行状态和风险评估，支持逾期提醒
- **状态快照** - 自动捕获事件状态快照，便于事后分析

## 🛠️ 技术栈

| 分类 | 技术 | 版本 |
|------|------|------|
| 语言 | Java | 17 |
| 框架 | Spring Boot | 3.2.5 |
| 数据库 | PostgreSQL | 15+ |
| ORM | Spring Data JPA | 3.2.x |
| 构建工具 | Maven | 3.8+ |
| 代码简化 | Lombok | 1.18.x |

## 🚀 快速开始

### 前置要求

- JDK 17+
- Maven 3.8+
- PostgreSQL 15+ 或 Docker

### 使用 Docker Compose 启动数据库

```bash
docker-compose up -d
```

数据库连接配置：
```
主机: localhost
端口: 5432
数据库: sre_impact_db
用户名: sre_user
密码: sre_pass
```

### 构建项目

```bash
mvn clean package -DskipTests
```

### 运行服务

```bash
mvn spring-boot:run
```

或使用打包后的 JAR：

```bash
java -jar target/sre-impact-api-1.0.0.jar
```

服务启动后访问: http://localhost:8000

### 健康检查

```bash
curl http://localhost:8000/health
```

## 📡 API 端点

### 服务组件 (Service Components)
| 方法 | 路径 | 描述 |
|------|------|------|
| GET | `/api/v1/components` | 获取组件列表 |
| POST | `/api/v1/components` | 创建组件 |
| GET | `/api/v1/components/{id}` | 获取组件详情 |
| PUT | `/api/v1/components/{id}` | 更新组件 |
| DELETE | `/api/v1/components/{id}` | 删除组件 |
| GET | `/api/v1/components/{id}/dependencies` | 获取依赖链 |

### 状态事件 (Status Events)
| 方法 | 路径 | 描述 |
|------|------|------|
| GET | `/api/v1/events` | 获取事件列表 |
| POST | `/api/v1/events` | 创建事件 |
| GET | `/api/v1/events/{id}` | 获取事件详情 |
| PUT | `/api/v1/events/{id}` | 更新事件 |
| POST | `/api/v1/events/{id}/transition` | 状态流转 |
| DELETE | `/api/v1/events/{id}` | 删除事件 |
| GET | `/api/v1/events/active/now` | 获取活跃事件 |

### 影响映射 (Impact Mappings)
| 方法 | 路径 | 描述 |
|------|------|------|
| GET | `/api/v1/impact-mappings` | 获取映射列表 |
| POST | `/api/v1/impact-mappings` | 创建映射 |
| GET | `/api/v1/impact-mappings/{id}` | 获取映射详情 |
| PUT | `/api/v1/impact-mappings/{id}` | 更新映射 |
| DELETE | `/api/v1/impact-mappings/{id}` | 删除映射 |

### 影响分数 (Impact Scores)
| 方法 | 路径 | 描述 |
|------|------|------|
| GET | `/api/v1/impact-scores` | 获取分数列表 |
| GET | `/api/v1/impact-scores/by-event/{id}` | 按事件查询分数 |
| POST | `/api/v1/impact-scores/calculate/{id}` | 计算影响分数 |
| POST | `/api/v1/impact-scores` | 手动创建分数 |
| DELETE | `/api/v1/impact-scores/{id}` | 删除分数 |

### 维护窗口 (Maintenance Windows)
| 方法 | 路径 | 描述 |
|------|------|------|
| GET | `/api/v1/maintenance-windows` | 获取窗口列表 |
| POST | `/api/v1/maintenance-windows` | 创建窗口 |
| GET | `/api/v1/maintenance-windows/{id}` | 获取窗口详情 |
| PUT | `/api/v1/maintenance-windows/{id}` | 更新窗口 |
| DELETE | `/api/v1/maintenance-windows/{id}` | 删除窗口 |

### 复盘动作 (Postmortem Actions)
| 方法 | 路径 | 描述 |
|------|------|------|
| GET | `/api/v1/postmortem-actions` | 获取动作列表（支持 status 过滤） |
| POST | `/api/v1/postmortem-actions` | 创建动作 |
| GET | `/api/v1/postmortem-actions/{id}` | 获取动作详情 |
| PUT | `/api/v1/postmortem-actions/{id}` | 更新动作 |
| POST | `/api/v1/postmortem-actions/{id}/close` | 关闭动作 |
| DELETE | `/api/v1/postmortem-actions/{id}` | 删除动作 |
| GET | `/api/v1/postmortem-actions/overdue/list` | 获取逾期动作 |
| GET | `/api/v1/postmortem-actions/risk/{id}` | 风险评估 |

### 状态快照 (Status Snapshots)
| 方法 | 路径 | 描述 |
|------|------|------|
| GET | `/api/v1/status-snapshots` | 获取快照列表 |
| GET | `/api/v1/status-snapshots/by-event/{id}` | 按事件查询快照 |
| POST | `/api/v1/status-snapshots` | 创建快照 |
| POST | `/api/v1/status-snapshots/capture/{id}` | 自动捕获快照 |
| DELETE | `/api/v1/status-snapshots/{id}` | 删除快照 |

### 健康检查 (Health Check)
| 方法 | 路径 | 描述 |
|------|------|------|
| GET | `/health` | 健康检查 |

## 📁 项目结构

```
sre-impact-api/
├── src/main/java/com/sre/impact/
│   ├── ImpactApplication.java          # Spring Boot 主启动类
│   ├── config/                         # 配置类
│   │   ├── AppConfig.java              # 应用配置
│   │   ├── DatabaseInitializer.java    # 数据库初始化
│   │   └── GlobalExceptionHandler.java # 全局异常处理
│   ├── controllers/                    # REST API 控制器
│   ├── dtos/                           # 数据传输对象
│   ├── models/                         # JPA 实体类
│   ├── repositories/                   # 数据访问层 (Spring Data JPA)
│   ├── services/                       # 业务逻辑层
│   └── utils/                          # 工具类
│       └── ImpactCalculator.java       # 影响分数计算器
├── src/main/resources/
│   └── application.properties          # 应用配置文件
├── src/test/                           # 单元测试
├── .env.example                        # 环境变量示例
├── .gitignore                          # Git 忽略规则
├── build.bat                           # Windows 构建脚本
├── build.sh                            # Linux/Mac 构建脚本
├── docker-compose.yml                  # PostgreSQL 容器配置
├── LICENSE                             # MIT 许可证
├── NOTICE                              # 版权声明
├── pom.xml                             # Maven 配置
└── README.md                           # 项目说明文档
```

## 🔧 配置说明

### 数据库配置

主要配置在 `application.properties` 文件中：

```properties
# 数据库连接
spring.datasource.url=jdbc:postgresql://localhost:5432/sre_impact_db
spring.datasource.username=sre_user
spring.datasource.password=sre_pass

# JPA 配置
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

# 服务端口
server.port=8000

# 日志级别
logging.level.root=INFO
logging.level.com.sre.impact=DEBUG
```

### 环境变量配置

复制 `.env.example` 并设置环境变量：

```bash
cp .env.example .env
# 编辑 .env 文件
```

## 📊 影响分数计算规则

影响分数基于以下因素计算：

| 因素 | 权重/规则 |
|------|-----------|
| 组件等级 | critical=10, high=7, medium=4, low=1 |
| 持续时间 | 事件持续分钟数 |
| 客户段数量 | 影响的客户段数 |
| 高峰窗口 | 9:00-11:00, 14:00-16:00 期间乘以 1.5 |
| 维护窗口 | 在维护时段内乘以 0.7 |

**严重性分级**:
- **P0**: >= 5000 分 - 严重影响，需立即处理
- **P1**: >= 2000 分 - 高影响，需尽快处理
- **P2**: >= 500 分 - 中等影响，按计划处理
- **P3**: >= 100 分 - 低影响，常规处理
- **P4**: < 100 分 - 轻微影响，可选处理

## 🧪 运行测试

```bash
# 运行所有测试
mvn test

# 运行特定测试
mvn test -Dtest=ImpactScoreServiceTest
```

## 🤝 贡献指南

欢迎贡献代码！请遵循以下步骤：

1. Fork 本仓库
2. 创建功能分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 创建 Pull Request

### 代码风格

- 遵循 Java 代码规范
- 使用 Lombok 简化代码
- 添加适当的注释
- 确保测试覆盖率

## 📄 许可证

本项目使用 MIT 许可证，详见 [LICENSE](LICENSE) 文件。

## 📞 联系方式

如有问题或建议，欢迎通过 GitHub Issues 联系。

---

*项目基于 Spring Boot 3.2.5 构建，专为 SRE 团队设计*
