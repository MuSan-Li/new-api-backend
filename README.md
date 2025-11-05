# New API Backend

一个基于 Spring Boot 3.4.1 的企业级后端开发框架，采用模块化设计，提供完整的权限管理、多租户、数据权限等功能。

## 📋 目录

- [技术栈](#技术栈)
- [项目结构](#项目结构)
- [快速开始](#快速开始)
- [配置说明](#配置说明)
- [模块说明](#模块说明)
- [构建与部署](#构建与部署)
- [开发规范](#开发规范)
- [常见问题](#常见问题)

## 🛠 技术栈

### 核心框架
- **Spring Boot** 3.4.1
- **Java** 17
- **Maven** 多模块项目管理

### 数据持久层
- **MyBatis Plus** 3.5.9
- **Druid** 数据库连接池
- **支持多数据源**：MySQL、Oracle、PostgreSQL、SQL Server、达梦、人大金仓、openGauss、TDengine

### 缓存与消息队列
- **Redis** (Redisson)
- **RocketMQ** / **Kafka** / **RabbitMQ**

### 其他组件
- **Spring Security** 安全框架
- **SpringDoc OpenAPI** (Swagger) API 文档
- **Knife4j** API 文档增强
- **Lombok** 简化代码
- **MapStruct** 对象映射
- **Hutool** 工具类库
- **Quartz** 定时任务

## 📁 项目结构

```
new-api-backend/
├── new-api-dependencies/          # 依赖管理模块 (BOM)
├── new-api-framework/             # 框架核心模块
│   ├── new-api-common/            # 公共模块
│   ├── new-api-boot-starter-web/  # Web 启动器
│   ├── new-api-boot-starter-mybatis/ # MyBatis 启动器
│   ├── new-api-boot-starter-redis/ # Redis 启动器
│   ├── new-api-boot-starter-security/ # 安全启动器
│   ├── new-api-boot-starter-websocket/ # WebSocket 启动器
│   ├── new-api-boot-starter-job/  # 定时任务启动器
│   ├── new-api-boot-starter-mq/   # 消息队列启动器
│   ├── new-api-boot-starter-excel/ # Excel 启动器
│   ├── new-api-boot-starter-monitor/ # 监控启动器
│   ├── new-api-boot-starter-protection/ # 保护启动器（限流、防重等）
│   ├── new-api-boot-starter-biz-tenant/ # 多租户启动器
│   ├── new-api-boot-starter-biz-ip/ # IP 地址解析启动器
│   └── new-api-boot-biz-data-permission/ # 数据权限启动器
├── new-api-module-system/         # 系统模块
│   ├── new-api-module-system-api/ # 系统 API 接口
│   └── new-api-module-system-biz/ # 系统业务实现
├── new-api-module-infra/          # 基础设施模块
│   ├── new-api-module-infra-api/  # 基础设施 API 接口
│   └── new-api-module-infra-biz/  # 基础设施业务实现
├── new-api-module-ai/             # AI 模块
│   ├── new-api-module-ai-api/     # AI API 接口
│   └── new-api-module-ai-biz/     # AI 业务实现
├── new-api-server/                # 服务启动模块
├── sql/                           # SQL 脚本
└── script/                        # 脚本目录
    ├── docker/                    # Docker 相关
    └── shell/                     # Shell 脚本
```

## 🚀 快速开始

### 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 5.7+ / PostgreSQL / Oracle 等数据库
- Redis 5.0+

### 1. 克隆项目

```bash
git clone <repository-url>
cd new-api-backend
```

### 2. 数据库初始化

执行 `sql/init.sql` 初始化数据库结构和数据。

```bash
mysql -u root -p < sql/init.sql
```

执行 `sql/quartz.sql` 初始化 Quartz 定时任务表。

```bash
mysql -u root -p < sql/quartz.sql
```

### 3. 修改配置

编辑 `new-api-server/src/main/resources/application-local.yaml`，修改数据库连接信息：

```yaml
spring:
  datasource:
    dynamic:
      datasource:
        master:
          url: jdbc:mysql://127.0.0.1:3306/ruoyi-vue-pro?useSSL=false&serverTimezone=Asia/Shanghai
          username: root
          password: your_password
```

修改 Redis 连接信息：

```yaml
spring:
  data:
    redis:
      host: 127.0.0.1
      port: 6379
      password: your_password
```

### 4. 配置包路径

确保 `application.yaml` 中的包路径配置正确：

```yaml
yudao:
  info:
    base-package: com.newapi  # 确保与项目实际包名一致
```

### 5. 编译运行

```bash
# 编译项目
mvn clean install -DskipTests

# 运行项目
cd new-api-server
mvn spring-boot:run

# 或者直接运行 jar
java -jar target/new-api-server.jar
```

### 6. 访问应用

- 应用地址：http://localhost:48080
- API 文档：http://localhost:48080/swagger-ui/index.html
- Knife4j 文档：http://localhost:48080/doc.html

## ⚙️ 配置说明

### 核心配置

#### 数据库配置

```yaml
spring:
  datasource:
    dynamic:
      primary: master
      datasource:
        master:
          url: jdbc:mysql://127.0.0.1:3306/ruoyi-vue-pro
          username: root
          password: your_password
          driver-class-name: com.mysql.cj.jdbc.Driver
```

#### MyBatis 配置

```yaml
mybatis-plus:
  configuration:
    map-underscore-to-camel-case: true
  global-config:
    db-config:
      id-type: NONE  # 智能模式，自动适配数据库
      logic-delete-value: 1
      logic-not-delete-value: 0
  type-aliases-package: com.newapi.module.*.dal.dataobject
```

#### Redis 配置

```yaml
spring:
  data:
    redis:
      host: 127.0.0.1
      port: 6379
      password: your_password
      database: 0
```

#### 包路径配置

```yaml
yudao:
  info:
    base-package: com.newapi  # 必须与项目包名一致
```

### 环境配置

项目支持多环境配置：

- `application.yaml` - 主配置文件
- `application-local.yaml` - 本地开发环境
- `application-dev.yaml` - 开发环境
- `application-prod.yaml` - 生产环境

通过 `spring.profiles.active` 指定激活的环境。

## 📦 模块说明

### new-api-dependencies

依赖管理模块（BOM），统一管理所有第三方依赖的版本。

### new-api-framework

框架核心模块，包含：

- **new-api-common**: 公共工具类、枚举、基础 POJO
- **new-api-boot-starter-web**: Web 相关功能（参数校验、异常处理、API 日志等）
- **new-api-boot-starter-mybatis**: MyBatis Plus 集成
- **new-api-boot-starter-redis**: Redis 集成
- **new-api-boot-starter-security**: Spring Security 安全框架
- **new-api-boot-starter-websocket**: WebSocket 支持
- **new-api-boot-starter-job**: Quartz 定时任务
- **new-api-boot-starter-mq**: 消息队列（RocketMQ/Kafka/RabbitMQ）
- **new-api-boot-starter-excel**: Excel 导入导出
- **new-api-boot-starter-monitor**: 监控和链路追踪
- **new-api-boot-starter-protection**: 接口保护（限流、防重、分布式锁等）
- **new-api-boot-starter-biz-tenant**: 多租户支持
- **new-api-boot-starter-biz-ip**: IP 地址解析
- **new-api-boot-biz-data-permission**: 数据权限

### new-api-module-system

系统管理模块，包含：

- 用户管理
- 角色管理
- 菜单管理
- 部门管理
- 岗位管理
- 字典管理
- 短信管理
- 操作日志
- 登录日志

### new-api-module-infra

基础设施模块，包含：

- 文件管理
- 配置管理
- 定时任务
- 代码生成
- API 访问日志
- API 错误日志
- 消息推送
- 文件存储（本地/OSS/S3）

### new-api-module-ai

AI 模块，支持多种大模型接入：

- 国内：通义千问、文心一言、讯飞星火、智谱 GLM、DeepSeek
- 国外：OpenAI、Ollama、Midjourney、StableDiffusion、Suno

## 🏗 构建与部署

### Maven 构建

```bash
# 清理并编译
mvn clean compile

# 打包（跳过测试）
mvn clean package -DskipTests

# 安装到本地仓库
mvn clean install -DskipTests
```

### Docker 部署

#### 1. 构建镜像

```bash
cd new-api-server
docker build -t new-api-server:latest .
```

#### 2. 运行容器

```bash
docker run -d \
  --name new-api-server \
  -p 48080:48080 \
  -e SPRING_PROFILES_ACTIVE=prod \
  -e JAVA_OPTS="-Xms512m -Xmx1024m" \
  new-api-server:latest
```

#### 3. 使用 Docker Compose

```bash
cd script/docker
docker-compose up -d
```

### 生产环境部署建议

1. **JVM 参数调优**

```bash
JAVA_OPTS="-Xms2g -Xmx4g -XX:+UseG1GC -XX:MaxGCPauseMillis=200"
```

2. **数据库连接池配置**

```yaml
spring:
  datasource:
    dynamic:
      druid:
        initial-size: 5
        min-idle: 5
        max-active: 20
        max-wait: 60000
```

3. **Redis 配置**

- 使用 Redis 集群或哨兵模式
- 配置合理的超时时间

4. **日志配置**

- 配置日志轮转
- 设置合理的日志级别

## 📝 开发规范

### 代码结构

```
module/
├── controller/     # 控制器层
├── service/        # 服务层
│   └── impl/      # 服务实现
├── dal/           # 数据访问层
│   ├── dataobject/ # 数据对象（DO）
│   └── mysql/     # Mapper 接口
├── convert/       # 对象转换
└── vo/           # 视图对象
    ├── req/      # 请求 VO
    └── resp/     # 响应 VO
```

### 命名规范

- **Controller**: `XxxController`
- **Service**: `XxxService` / `XxxServiceImpl`
- **Mapper**: `XxxMapper`
- **DO**: `XxxDO`
- **VO**: `XxxReqVO` / `XxxRespVO`
- **DTO**: `XxxDTO`

### API 设计规范

- RESTful API 设计
- 统一响应格式：`CommonResult<T>`
- 统一异常处理
- 接口版本控制

### 数据库规范

- 表名使用下划线命名：`system_user`
- 字段名使用下划线命名：`user_name`
- 必须包含创建时间、更新时间、创建者、更新者字段
- 使用逻辑删除

## ❓ 常见问题

### 1. Maven 编译失败

**问题**: 依赖版本缺失

**解决**: 确保 `new-api-dependencies` 模块已正确配置，并在根 `pom.xml` 中导入 BOM。

### 2. MyBatis Mapper 扫描不到

**问题**: 启动时报 `ApiAccessLogMapper` 找不到

**解决**: 检查 `application.yaml` 中的 `yudao.info.base-package` 配置，确保与项目包名一致（`com.newapi`）。

### 3. 数据库连接失败

**解决**: 
- 检查数据库地址、端口、用户名、密码
- 确认数据库已创建
- 检查防火墙和网络连接

### 4. Redis 连接失败

**解决**:
- 检查 Redis 服务是否启动
- 验证 Redis 连接配置
- 检查 Redis 密码是否正确

### 5. 端口被占用

**解决**: 修改 `application.yaml` 中的 `server.port` 配置，或关闭占用端口的进程。

### 6. 包路径问题

**问题**: 扫描不到某些类

**解决**: 
- 确保 `@SpringBootApplication(scanBasePackages = {"com.newapi"})` 配置正确
- 检查 `yudao.info.base-package` 配置

## 📄 许可证

查看 [LICENSE](LICENSE) 文件了解详情。

## 🤝 贡献

欢迎提交 Issue 和 Pull Request！

## 📞 联系方式

如有问题，请通过以下方式联系：

- 提交 Issue
- 发送邮件 exotisch@163.com

---

**注意**: 本项目基于 Spring Boot 3.4.1 构建，请确保使用 JDK 17 或更高版本。

