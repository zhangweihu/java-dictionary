# Dictionary - DDD 架构字典服务

基于 **DDD（领域驱动设计）** 四层架构的字典服务项目。

## 技术栈

| 类别 | 技术 | 版本 |
|------|------|------|
| 框架 | Spring Boot | 3.2.5 |
| ORM | MyBatis-Plus | 3.5.6 |
| 数据库 | MySQL | 8.0 |
| 缓存 | Redis | 7.x |
| 认证 | JWT (jjwt) | 0.12.5 |
| 安全 | Spring Security | 6.x |
| 工具 | Lombok, SLF4J + Logback | - |
| 文档 | Knife4j | 4.5.0 |
| 部署 | Docker + Docker Compose | - |

## DDD 四层架构

```
src/main/java/com/dictionary/
├── DictionaryApplication.java          # 启动类
├── interfaces/                          # 接口层（用户界面层）
│   ├── controller/                     # REST Controller
│   │   ├── AuthController.java         # 认证接口
│   │   └── WordController.java         # 词条接口
│   └── dto/                            # 数据传输对象
│       ├── LoginRequest.java
│       ├── RegisterRequest.java
│       ├── LoginResult.java
│       ├── WordRequest.java
│       └── WordResponse.java
├── application/                         # 应用层
│   └── service/
│       ├── AuthAppService.java         # 认证应用服务
│       └── WordAppService.java         # 词条应用服务
├── domain/                              # 领域层（核心）
│   ├── model/                          # 领域实体
│   │   ├── User.java
│   │   └── Word.java
│   ├── repository/                     # 仓储接口
│   │   ├── UserRepository.java
│   │   └── WordRepository.java
│   └── service/                        # 领域服务
│       ├── UserDomainService.java
│       └── WordDomainService.java
├── infrastructure/                      # 基础设施层
│   ├── config/                         # 配置
│   │   ├── MyBatisPlusConfig.java
│   │   ├── RedisConfig.java
│   │   └── SecurityConfig.java
│   ├── persistence/                    # 持久化
│   │   ├── mapper/                    # MyBatis-Plus Mapper
│   │   ├── po/                         # 持久化对象
│   │   └── repository/                 # 仓储实现
│   └── security/                       # 安全
│       ├── JwtTokenProvider.java       # JWT 工具
│       └── JwtAuthenticationFilter.java # JWT 过滤器
└── common/                              # 公共模块
    ├── result/                         # 统一响应
    └── exception/                      # 异常处理
```

## 快速开始

### 1. 本地开发

```bash
# 确保 MySQL 和 Redis 已启动

# 初始化数据库
mysql -u root -p < sql/init.sql

# 编译运行
mvn clean package -DskipTests
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### 2. Docker 部署

```bash
# 构建并启动所有服务
docker-compose --env-file .env up -d

# 查看日志
docker-compose logs -f app

# 停止
docker-compose down
```

## API 文档

启动后访问: http://localhost:8080/doc.html

## 接口列表

### 认证
| 方法 | 路径 | 说明 | 认证 |
|------|------|------|------|
| POST | /api/auth/register | 注册 | 否 |
| POST | /api/auth/login | 登录 | 否 |

### 词条
| 方法 | 路径 | 说明 | 认证 |
|------|------|------|------|
| GET | /api/words/{id} | 查询词条 | 是 |
| GET | /api/words/search?keyword=xxx | 搜索词条 | 是 |
| POST | /api/words | 新增词条 | 是 |
| PUT | /api/words/{id} | 更新词条 | 是 |
| DELETE | /api/words/{id} | 删除词条 | 是 |

## 认证说明

- 登录后获得 `accessToken`（2小时有效）和 `refreshToken`（7天有效）
- 请求需携带 `Authorization: Bearer {accessToken}` 头
