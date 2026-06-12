# 在线购物商城系统

一个基于Java SE开发的在线购物商城系统，支持用户、商户、管理员三种角色，提供完整的购物流程和物流跟踪功能。

## 项目演进

本项目分三个阶段迭代开发：
- **第一阶段**：Java SE桌面客户端（当前仓库）
- **第二阶段**：Android Studio移动端应用
- **第三阶段**：SpringBoot后端服务

## 功能特性

### 用户系统
- 注册登录与信息管理
- 地址管理（添加、选择、保存）
- 商品浏览与多条件搜索（价格范围、商品名、关键词、商户名）
- 购物车管理（添加、移除、修改数量、清空、批量购买）
- 订单购买与支付
- 购物记录查询（按序号、商品名、数量、物流公司、到货状态）
- 会员等级系统（普通用户 → 普通会员 → 高级会员）

### 商户系统
- 商品发布（名称、价格、库存、描述、地址、关键词）
- 商品信息修改（价格、库存、状态、描述、地址）
- 商品列表查看

### 管理员系统
- 用户信息审核
- 商品信息审核
- 用户密码重置

### 物流系统
- 自动分配物流公司（负载均衡策略）
- 物流状态跟踪（派送中 → 已送达 → 已收货）
- 多线程模拟物流运输过程

## 技术架构

```
src/
├── OnlineShoppingStore.java    # 主类，单例模式管理全局状态
├── User.java                   # 用户类
├── Customer.java               # 消费者基类
├── Merchant.java               # 商户类
├── Adminster.java              # 管理员类
├── Good.java                   # 商品类
├── CustomeGood.java            # 购物车商品类
├── PayedCustomedGood.java      # 已支付商品类
├── Logistics.java              # 物流公司类（实现Runnable）
├── Transport.java              # 运输订单类
├── Address.java                # 地址类
├── Strategy.java               # 策略模式与函数式接口
├── Time.java                   # 时间工具类
├── ColorText.java              # 控制台颜色输出
├── ClearConsole.java           # 控制台清屏
└── Resource/                   # 数据存储目录
    ├── AccountInfo.csv         # 用户账户信息
    ├── Adminster.csv           # 管理员信息
    ├── Good.csv                # 商品信息
    ├── GoodAddress.csv         # 商品地址
    ├── GoodKeyWord.csv         # 商品关键词
    ├── ShoppingCart.csv        # 购物车数据
    ├── ShoppingLog.csv         # 购物记录
    ├── Logistics.csv           # 物流公司
    ├── LogisticsInfo.csv       # 物流信息
    ├── MerchantInfo.csv        # 商户信息
    ├── MerchantAddress.csv     # 商户地址
    ├── UserAddress.csv         # 用户地址
    └── ImportantInfo.csv       # 系统重要信息
```

## 技术亮点

### 设计模式
- **单例模式**：`OnlineShoppingStore`类保证全局唯一实例
- **策略模式**：`SearchWay`接口实现灵活的商品搜索
- **函数式接口**：`DataProcessor`、`Operation`、`AccountIn`简化代码逻辑

### 函数式编程
- 使用Lambda表达式简化集合操作
- Stream API实现数据过滤与查询
- 方法引用提升代码可读性

### 数据持久化
- CSV文件存储所有业务数据
- 统一的文件读写接口
- 数据导入导出自动化

### 多线程
- `Logistics`类实现`Runnable`接口
- 模拟物流运输过程
- 异步更新物流状态

## 运行方式

### 环境要求
- JDK 8 或更高版本

### 编译运行
```bash
# 进入项目目录
cd "Online Shopping Store"

# 编译
javac -d out -sourcepath src src/OnlineShoppingStore.java

# 运行
java -cp out OnlineShoppingStore
```

或在IDE中直接运行`OnlineShoppingStore.java`

## 默认账户

| 角色 | 账号 | 密码 |
|------|------|------|
| 管理员 | admin | admin |

用户和商户账户需自行注册。

## 会员等级规则

| 等级 | 累计消费 | 配送费优惠 |
|------|----------|------------|
| 普通用户 | < 1000元 | 无优惠 |
| 普通会员 | ≥ 1000元 | 跨省配送10元 |
| 高级会员 | ≥ 10000元 | 免配送费 |

## 后续迭代

- **移动端**：Android Studio开发原生应用
- **后端服务**：SpringBoot实现RESTful API，提供数据查询服务

## 许可证

MIT License
