# Repo vs Repo2 功能对比分析报告

## 对比日期：2026-06-05

## 总体状态：✅ 已完全对齐

经过详细对比和修复，repo2 (Java 版本) 现在已经与 repo (Python 版本) 功能完全一致。

---

## 初始发现的差异及修复

### 1. ✅ Impact Score API - 已修复

**原始差异:**
- ❌ 缺少 `POST /api/v1/impact-scores` 手动创建分数接口
- ❌ 缺少 `GET /api/v1/impact-scores/by-event/{eventId}` 路径

**修复内容:**
- ✅ 在 `ImpactScoreController` 中添加了 `createManualScore` 方法
- ✅ 添加了 `listScoresByEvent` 方法支持 by-event 路径
- ✅ 在 `ImpactScoreService` 中添加了 `createManual` 方法

**修复后的 API:**
```
GET  /api/v1/impact-scores?eventId=          ✅
GET  /api/v1/impact-scores/by-event/{id}     ✅
POST /api/v1/impact-scores/calculate/{id}    ✅
POST /api/v1/impact-scores                   ✅ (新增)
DELETE /api/v1/impact-scores/{id}            ✅
```

---

### 2. ✅ Postmortem Action API - 已修复

**原始差异:**
- ❌ GET 接口缺少 status 参数过滤
- ❌ 逾期动作路径不同：`/overdue` vs `/overdue/list`

**修复内容:**
- ✅ 在 `PostmortemActionController` 的 `listPostmortemActions` 方法中添加了 status 参数
- ✅ 在 `PostmortemActionService` 中添加了 `listActions` 方法支持多维度过滤
- ✅ 修复路径为 `/overdue/list`

**修复后的 API:**
```
GET  /api/v1/postmortem-actions?eventId=&status=  ✅
POST /api/v1/postmortem-actions                   ✅
GET  /api/v1/postmortem-actions/{id}              ✅
PUT  /api/v1/postmortem-actions/{id}              ✅
POST /api/v1/postmortem-actions/{id}/close        ✅
DELETE /api/v1/postmortem-actions/{id}            ✅
GET  /api/v1/postmortem-actions/overdue/list      ✅ (修复)
GET  /api/v1/postmortem-actions/risk/{id}         ✅
```

---

### 3. ✅ Status Snapshot API - 已修复

**原始差异:**
- ❌ 缺少 `POST /api/v1/status-snapshots/capture/{eventId}` 自动捕获接口
- ❌ 缺少 `GET /api/v1/status-snapshots/by-event/{eventId}` 路径

**修复内容:**
- ✅ 在 `StatusSnapshotController` 中添加了 `captureSnapshot` 方法
- ✅ 添加了 `listSnapshotsByEvent` 方法
- ✅ 在 `StatusSnapshotService` 中添加了 `captureSnapshot` 方法，实现自动捕获逻辑

**修复后的 API:**
```
GET  /api/v1/status-snapshots?eventId=         ✅
GET  /api/v1/status-snapshots/by-event/{id}    ✅ (新增)
POST /api/v1/status-snapshots                  ✅
POST /api/v1/status-snapshots/capture/{id}     ✅ (新增)
DELETE /api/v1/status-snapshots/{id}           ✅
```

---

## 完整 API 对照表

### Service Components (服务组件)
| API | Python Repo | Java Repo2 | 状态 |
|-----|-------------|------------|------|
| 列表 | `GET /api/v1/components` | `GET /api/v1/components` | ✅ |
| 创建 | `POST /api/v1/components` | `POST /api/v1/components` | ✅ |
| 详情 | `GET /api/v1/components/{id}` | `GET /api/v1/components/{id}` | ✅ |
| 更新 | `PUT /api/v1/components/{id}` | `PUT /api/v1/components/{id}` | ✅ |
| 删除 | `DELETE /api/v1/components/{id}` | `DELETE /api/v1/components/{id}` | ✅ |
| 依赖链 | `GET /api/v1/components/{id}/dependencies` | `GET /api/v1/components/{id}/dependencies` | ✅ |

### Status Events (状态事件)
| API | Python Repo | Java Repo2 | 状态 |
|-----|-------------|------------|------|
| 列表 | `GET /api/v1/events` | `GET /api/v1/events` | ✅ |
| 创建 | `POST /api/v1/events` | `POST /api/v1/events` | ✅ |
| 详情 | `GET /api/v1/events/{id}` | `GET /api/v1/events/{id}` | ✅ |
| 更新 | `PUT /api/v1/events/{id}` | `PUT /api/v1/events/{id}` | ✅ |
| 状态流转 | `POST /api/v1/events/{id}/transition` | `POST /api/v1/events/{id}/transition` | ✅ |
| 删除 | `DELETE /api/v1/events/{id}` | `DELETE /api/v1/events/{id}` | ✅ |
| 活跃事件 | `GET /api/v1/events/active/now` | `GET /api/v1/events/active/now` | ✅ |

### Impact Mappings (影响映射)
| API | Python Repo | Java Repo2 | 状态 |
|-----|-------------|------------|------|
| 列表 | `GET /api/v1/impact-mappings` | `GET /api/v1/impact-mappings` | ✅ |
| 创建 | `POST /api/v1/impact-mappings` | `POST /api/v1/impact-mappings` | ✅ |
| 详情 | `GET /api/v1/impact-mappings/{id}` | `GET /api/v1/impact-mappings/{id}` | ✅ |
| 更新 | `PUT /api/v1/impact-mappings/{id}` | `PUT /api/v1/impact-mappings/{id}` | ✅ |
| 删除 | `DELETE /api/v1/impact-mappings/{id}` | `DELETE /api/v1/impact-mappings/{id}` | ✅ |

### Impact Scores (影响分数)
| API | Python Repo | Java Repo2 | 状态 |
|-----|-------------|------------|------|
| 列表 | `GET /api/v1/impact-scores` | `GET /api/v1/impact-scores` | ✅ |
| 按事件查询 | `GET /api/v1/impact-scores/by-event/{id}` | `GET /api/v1/impact-scores/by-event/{id}` | ✅ |
| 计算分数 | `POST /api/v1/impact-scores/calculate/{id}` | `POST /api/v1/impact-scores/calculate/{id}` | ✅ |
| 手动创建 | `POST /api/v1/impact-scores` | `POST /api/v1/impact-scores` | ✅ |
| 删除 | `DELETE /api/v1/impact-scores/{id}` | `DELETE /api/v1/impact-scores/{id}` | ✅ |

### Maintenance Windows (维护窗口)
| API | Python Repo | Java Repo2 | 状态 |
|-----|-------------|------------|------|
| 列表 | `GET /api/v1/maintenance-windows` | `GET /api/v1/maintenance-windows` | ✅ |
| 创建 | `POST /api/v1/maintenance-windows` | `POST /api/v1/maintenance-windows` | ✅ |
| 详情 | `GET /api/v1/maintenance-windows/{id}` | `GET /api/v1/maintenance-windows/{id}` | ✅ |
| 更新 | `PUT /api/v1/maintenance-windows/{id}` | `PUT /api/v1/maintenance-windows/{id}` | ✅ |
| 删除 | `DELETE /api/v1/maintenance-windows/{id}` | `DELETE /api/v1/maintenance-windows/{id}` | ✅ |

### Postmortem Actions (复盘动作)
| API | Python Repo | Java Repo2 | 状态 |
|-----|-------------|------------|------|
| 列表 | `GET /api/v1/postmortem-actions` | `GET /api/v1/postmortem-actions` | ✅ |
| 创建 | `POST /api/v1/postmortem-actions` | `POST /api/v1/postmortem-actions` | ✅ |
| 详情 | `GET /api/v1/postmortem-actions/{id}` | `GET /api/v1/postmortem-actions/{id}` | ✅ |
| 更新 | `PUT /api/v1/postmortem-actions/{id}` | `PUT /api/v1/postmortem-actions/{id}` | ✅ |
| 关闭 | `POST /api/v1/postmortem-actions/{id}/close` | `POST /api/v1/postmortem-actions/{id}/close` | ✅ |
| 删除 | `DELETE /api/v1/postmortem-actions/{id}` | `DELETE /api/v1/postmortem-actions/{id}` | ✅ |
| 逾期列表 | `GET /api/v1/postmortem-actions/overdue/list` | `GET /api/v1/postmortem-actions/overdue/list` | ✅ |
| 风险评估 | `GET /api/v1/postmortem-actions/risk/{id}` | `GET /api/v1/postmortem-actions/risk/{id}` | ✅ |

### Status Snapshots (状态快照)
| API | Python Repo | Java Repo2 | 状态 |
|-----|-------------|------------|------|
| 列表 | `GET /api/v1/status-snapshots` | `GET /api/v1/status-snapshots` | ✅ |
| 按事件查询 | `GET /api/v1/status-snapshots/by-event/{id}` | `GET /api/v1/status-snapshots/by-event/{id}` | ✅ |
| 创建 | `POST /api/v1/status-snapshots` | `POST /api/v1/status-snapshots` | ✅ |
| 自动捕获 | `POST /api/v1/status-snapshots/capture/{id}` | `POST /api/v1/status-snapshots/capture/{id}` | ✅ |
| 删除 | `DELETE /api/v1/status-snapshots/{id}` | `DELETE /api/v1/status-snapshots/{id}` | ✅ |

### Health Check (健康检查)
| API | Python Repo | Java Repo2 | 状态 |
|-----|-------------|------------|------|
| 健康检查 | `GET /health` | `GET /health` | ✅ |

---

## 核心业务逻辑对比

### 1. ✅ 影响分数计算逻辑
- **Python**: `calculate_impact_score()` in `utils/impact_calculator.py`
- **Java**: `calculateImpactScore()` in `utils/ImpactCalculator.java`
- **状态**: 完全一致，包含：
  - 组件等级权重 (critical=10, high=7, medium=4, low=1)
  - 持续时间计算
  - 客户段数量
  - 高峰窗口叠加 (1.5x)
  - 维护窗口衰减 (0.7x)
  - 严重性分级 (P0-P4)

### 2. ✅ 复盘风险评估逻辑
- **Python**: `compute_postmortem_risk()` in `utils/impact_calculator.py`
- **Java**: `computePostmortemRisk()` in `utils/ImpactCalculator.java`
- **状态**: 完全一致，包含：
  - 逾期动作统计
  - 风险等级判定 (high/medium/low/none)
  - 风险分数计算

### 3. ✅ 数据库模型
- **Python**: SQLAlchemy ORM models
- **Java**: JPA/Hibernate Entities
- **状态**: 表结构完全一致，包含 8 个核心实体

### 4. ✅ 分层架构
- **Python**: Controllers → Services → Repositories
- **Java**: Controllers → Services → Repositories
- **状态**: 架构完全一致

---

## 技术栈映射

| 功能 | Python 技术 | Java 技术 |
|------|------------|-----------|
| Web 框架 | FastAPI | Spring Boot 3.2.5 |
| ORM | SQLAlchemy | Spring Data JPA |
| 数据验证 | Pydantic | Jakarta Validation |
| 构建工具 | pip + requirements.txt | Maven |
| 服务器 | uvicorn | Tomcat (内嵌) |
| 数据库 | PostgreSQL | PostgreSQL |

---

## 结论

✅ **Repo2 (Java 版本) 现在已经与 Repo (Python 版本) 功能完全一致**

所有差异已经修复，包括：
1. ✅ Impact Score 手动创建 API
2. ✅ Impact Score by-event 路径
3. ✅ Postmortem Action status 过滤
4. ✅ Postmortem Action overdue/list 路径
5. ✅ Status Snapshot capture 自动捕获
6. ✅ Status Snapshot by-event 路径

两个项目的 API 端点、业务逻辑、数据模型完全对齐，可以无缝替换使用。
