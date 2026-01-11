# MES 制造执行系统

一个基于 Spring Boot + Vue 3 的制造执行系统（Manufacturing Execution System），提供生产管理、质量管理、设备管理、物料管理等核心功能。

## 功能特性

- **工作台**：实时展示生产概况、订单状态、设备状态、质量统计等关键指标
- **生产管理**：生产订单管理、生产计划制定、生产进度跟踪
- **质量管理**：质量检验管理、质量记录管理、质量分析统计
- **设备管理**：设备信息管理、设备维护管理、设备状态监控
- **物料管理**：物料信息管理、物料库存管理、物料出入库管理
- **报表统计**：生产报表、质量报表、设备报表、趋势分析

## 技术栈

### 后端
- Java 17
- Spring Boot 3.x
- MyBatis-Plus
- MySQL 8.0
- Spring Security

### 前端
- Vue 3
- TypeScript
- Element Plus
- Axios
- ECharts
- Vue Router

## 项目结构

```
mes/
├── mes-frontend/          # 前端项目
│   ├── src/
│   │   ├── api/          # API接口
│   │   ├── assets/       # 静态资源
│   │   ├── components/   # 公共组件
│   │   ├── router/       # 路由配置
│   │   ├── stores/       # 状态管理
│   │   ├── utils/        # 工具函数
│   │   └── views/        # 页面组件
│   └── package.json
│
└── mes-parent/           # 后端项目
    ├── mes-common/       # 公共模块
    ├── mes-controller/   # 控制器模块
    ├── mes-system/       # 系统管理模块
    ├── mes-equipment/    # 设备管理模块
    ├── mes-production/   # 生产管理模块
    ├── mes-material/     # 物料管理模块
    ├── mes-quality/      # 质量管理模块
    ├── mes-report/       # 报表统计模块
    └── pom.xml
```

## 快速开始

### 环境要求

- JDK 17+
- Node.js 16+
- MySQL 8.0+
- Maven 3.6+

### 后端启动

1. 克隆项目
```bash
git clone https://github.com/yourusername/mes.git
cd mes/mes-parent
```

2. 配置数据库
```bash
# 创建数据库
mysql -u root -p
CREATE DATABASE mes DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

3. 修改配置文件
编辑 `mes-controller/src/main/resources/application.yml`，配置数据库连接信息

4. 启动后端服务
```bash
cd mes-controller
mvn spring-boot:run
```

后端服务将在 http://localhost:8080 启动

### 前端启动

1. 进入前端目录
```bash
cd mes-frontend
```

2. 安装依赖
```bash
npm install
```

3. 启动开发服务器
```bash
npm run dev
```

前端服务将在 http://localhost:5173 启动

## 使用说明

### 默认账号

- 用户名：admin
- 密码：123456

### 主要功能模块

1. **工作台**
   - 查看生产订单统计
   - 查看设备状态概览
   - 查看质量检验统计
   - 查看延期订单提醒

2. **生产管理**
   - 创建生产订单
   - 编辑订单信息
   - 开始生产/完成订单
   - 取消订单

3. **质量管理**
   - 创建质量检验
   - 记录检验结果
   - 查看质量分析图表
   - 统计合格率

4. **设备管理**
   - 添加设备信息
   - 记录设备维护
   - 查看设备状态
   - 设备故障管理

5. **物料管理**
   - 添加物料信息
   - 管理物料库存
   - 物料出入库记录

6. **报表统计**
   - 生产报表统计
   - 质量报表统计
   - 设备报表统计
   - 趋势分析图表

## 开发指南

### 添加新模块

1. 在 `mes-parent` 下创建新的 Maven 模块
2. 在 `mes-controller` 中添加对应的 Controller
3. 在 `mes-frontend/src/api` 中添加 API 接口
4. 在 `mes-frontend/src/views` 中创建页面组件
5. 在 `mes-frontend/src/router` 中配置路由

### 代码规范

- 后端遵循阿里巴巴 Java 开发手册
- 前端遵循 Vue 3 风格指南
- 使用 TypeScript 进行类型检查

## 常见问题

### 后端启动失败

- 检查 JDK 版本是否为 17+
- 检查 MySQL 服务是否启动
- 检查数据库连接配置是否正确

### 前端启动失败

- 检查 Node.js 版本是否为 16+
- 删除 `node_modules` 和 `package-lock.json` 后重新安装依赖
- 检查端口 5173 是否被占用

## 贡献指南

欢迎提交 Issue 和 Pull Request！

## 许可证

MIT License
