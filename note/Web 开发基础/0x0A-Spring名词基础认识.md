

**框架**：别人搭好的半成品

每个项目都要干的活：

- 接收请求，找到该调用的方法
- 解析参数，转成 Java 对象
- 把返回的对象转成 JSON
- 连接数据库、管理连接

而把上方通用的功能融合起来，就成了一个框架

作为半成品，我们只需要完善我们自己的业务功能即可

Spring，就是 Java 后端用得最多的一套框架



**Spring 家族**

- Spring Framework，Spring 的核心，管理对象、AOP、事务
  - Spring MVC 作为其一部分，处理网页请求
- Spring Boot，在 Spring 的基础上，把常用配置做好了，几分钟即可搭建好项目
- Spring Cloud，微服务，把一个大系统拆成多个小服务

伴随的还有，Spring Data、Spring Security





以前只用 Spring 写一个网站，光配置文件就要写好几个

web.xml 里配置处理请求的 Servlet，还要再写一个 Spring 的配置文件，再装一个 Tomcat，把项目放进去



而用 Spring Boot，一个依赖、一个启动类，运行 main 方法，网站就跑起来了

这就是为什么，网站的新项目，都用 Spring Boot