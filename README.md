# Spring Boot Hello World with Security

这是一个使用Spring Boot 3.2.0实现的简单项目，包含Spring Security认证和HelloWorld API。

## 项目结构

```
backend-test/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/helloworld/
│   │   │       ├── HelloWorldApplication.java
│   │   │       ├── HelloWorldController.java
│   │   │       └── SecurityConfig.java
│   │   └── resources/
│   │       └── application.properties
├── pom.xml
└── README.md
```

## 功能说明

1. 实现了一个GET方法的HelloWorld API，路径为`/hello`，返回字符串"Hello World"
2. 集成了Spring Security认证
3. 提供基于用户名/密码的登录功能（用户名：test，密码：123456）
4. 提供了一个公开的登录提示API

## 运行项目

1. 确保已安装JDK 17+和Maven

2. 在项目根目录下运行以下命令下载依赖并构建项目：
   ```bash
   mvn clean install
   ```

3. 启动应用程序：
   ```bash
   mvn spring-boot:run
   ```
   
   或者
   
   ```bash
   java -jar target/helloworld-1.0.0.jar
   ```

## 使用API

1. 访问HelloWorld API：
   ```
   GET http://localhost:8080/hello
   ```
   该接口需要认证，如果没有登录会重定向到登录页面。

2. 获取登录提示信息：
   ```
   GET http://localhost:8080/api/public/login
   ```
   这个接口是公开的，不需要认证，会返回登录提示信息。

3. 登录：
   访问任何受保护的URL都会重定向到登录页面，或者可以直接访问：
   ```
   GET http://localhost:8080/login
   ```
   
   使用以下凭据登录：
   - 用户名: `test`
   - 密码: `123456`

4. 也可以使用HTTP Basic认证：
   ```
   GET http://localhost:8080/hello
   Authorization: Basic dGVzdDoxMjM0NTY=
   ```

## 配置

用户名和密码在以下两个地方配置：
1. [SecurityConfig.java](src/main/java/com/example/helloworld/SecurityConfig.java) - 编程方式配置
2. [application.properties](src/main/resources/application.properties) - 属性配置（可选）

默认端口为8080，可以在[application.properties](src/main/resources/application.properties)中修改。