# 基于 Spring Boot + Vue 的科研项目与设备管理系统

本项目是一个前后端分离的 Web 管理系统，主要面向科研项目、实验设备和系统权限等信息的统一管理。项目后端基于 RuoYi / Spring Boot 框架开发，前端基于 Vue3、TypeScript 和 Element Plus 实现，通过 RESTful API 完成前后端数据交互。

## 一、项目目录

```text
backend/   Java 后端项目，基于 RuoYi / Spring Boot / MyBatis
frontend/  Vue3 前端项目，基于 TypeScript / Vite / Element Plus
```

## 二、技术栈

### 后端技术

- Java 8
- Spring Boot 2.5
- RuoYi 后台管理框架
- Spring Security
- JWT 登录认证
- Redis 缓存
- MyBatis 数据持久层
- MySQL 数据库
- PageHelper 分页插件
- Maven 项目构建工具

### 前端技术

- Vue 3
- TypeScript
- Vite
- Element Plus
- Axios
- Vue Router
- Vuex
- ECharts
- npm / yarn

## 三、主要功能

- 登录认证：支持验证码登录、用户身份校验和 JWT Token 鉴权。
- 权限管理：支持用户、角色、菜单等后台基础权限管理。
- 科研项目管理：支持科研项目信息的查询、新增、修改和删除。
- 设备管理：支持实验设备信息维护、设备列表查询和状态管理。
- 字典管理：支持系统常用数据字典维护，方便页面选项统一管理。
- 系统管理：提供用户管理、角色管理、菜单管理、部门管理等基础功能。
- 前后端分离：前端通过 Axios 调用后端接口，后端以 JSON 格式返回数据。

## 四、后端说明

后端目录位于 `backend/`，主要模块如下：

- `backend/ruoyi-admin`：系统启动入口和控制层接口，包含主启动类 `RuoYiApplication.java`。
- `backend/ruoyi-framework`：系统通用框架模块，包含安全认证、配置、过滤器等公共能力。
- `backend/ruoyi-system`：系统管理模块，包含用户、角色、菜单、部门、字典等基础功能。
- `backend/ruoyi-teach`：课程项目业务模块，包含科研项目、设备管理等业务代码。

常见接口示例：

- `/system/user/getCaptcha`：获取登录验证码。
- `/system/user/login`：用户登录，登录成功后返回 Token。
- `/research/ProjectInfo/list`：查询科研项目列表。
- `/research/ProjectInfo/add`：新增科研项目。
- `/research/ProjectInfo/edit`：修改科研项目信息。
- `/research/ProjectInfo/delete/{id}`：删除科研项目。
- `/device/falldowndevice/list`：查询设备列表。

后端整体流程：

```text
前端页面发起请求
        ↓
Controller 接收请求
        ↓
Service 处理业务逻辑
        ↓
Mapper 操作数据库
        ↓
返回 JSON 数据给前端
```

## 五、前端说明

前端目录位于 `frontend/`，主要目录如下：

- `frontend/src/views/login`：登录页面。
- `frontend/src/views/research/project`：科研项目管理页面。
- `frontend/src/views/device/falldowndevice`：设备管理页面。
- `frontend/src/views/system`：系统管理相关页面。
- `frontend/src/api`：前端 Axios 接口封装。
- `frontend/src/router`：前端路由配置。
- `frontend/src/store`：全局状态管理。

前端主要负责页面展示、表单输入、按钮操作和接口调用。例如用户点击“查询”按钮后，前端会通过 Axios 请求后端列表接口，后端查询数据库后返回数据，前端再渲染到表格中。

## 六、运行方式

### 1. 后端运行

进入后端目录：

```bash
cd backend
mvn clean package
```

也可以使用 IDEA 打开后端项目，运行启动类：

```text
backend/ruoyi-admin/src/main/java/com/ruoyi/RuoYiApplication.java
```

运行前需要准备：

- 安装并启动 MySQL。
- 安装并启动 Redis。
- 导入项目提供的 SQL 数据库脚本。
- 检查数据库连接配置是否正确。

常见配置文件位置：

```text
backend/ruoyi-admin/src/main/resources/application.yml
backend/ruoyi-admin/src/main/resources/application-druid.yml
```

### 2. 前端运行

进入前端目录：

```bash
cd frontend
npm install
npm run dev
```

如果接口地址不一致，需要检查前端环境配置文件，例如：

```text
frontend/.env.development
```

## 七、项目特点

本项目采用前后端分离架构，后端负责数据处理、权限控制和接口提供，前端负责页面展示和用户交互。系统基于 RuoYi 框架开发，具备较完整的后台管理基础能力，适合扩展科研项目管理、设备管理等业务模块。

在课程项目中，本系统重点体现了以下内容：

- Spring Boot 后端接口开发。
- MyBatis 数据库访问。
- Vue 前端页面开发。
- Axios 前后端接口联调。
- JWT 登录认证和权限控制。
- 业务数据的增删改查。

## 八、课程报告说明

本仓库用于课程项目源码提交和课程报告引用。报告中的项目一对应本仓库，主要展示基于 Spring Boot + Vue 的科研项目与设备管理系统的设计、实现和运行效果。
