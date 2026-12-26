



关于 Spring Boot 的内嵌 Tomcat：

Tomcat 是一个 Web 服务器，守在一个端口上，收下浏览器的请求，交给我们的程序

以前，先装一个 Tomcat

1. 下载、安装 Tomcat
2. 项目打成 war 包
3. 放进 Tomcat 的 webapps
4. 启动 Tomcat

现在，Tomcat 就在项目中

1. tomcat-embed-core，一个 jar 包
2. 运行启动类 main 方法，就自动加载 Tomcat







遇到端口冲突：

1. 关闭占用该端口的程序：

```cmd
netstat -ano | findstr :8080

taskkill /PID 28500 /F
```

2. 更换程序的启动端口
   1. `src/main/resources/application.properties`，新加词条 `server.port=6666`