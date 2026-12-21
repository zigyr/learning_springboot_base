![image-20261221202144800](0x0D-SpringBoot%E7%9A%84%E9%A1%B9%E7%9B%AE%E7%BB%93%E6%9E%84/image-20261221202144800.png)

- `src/main/java/com.study.demo/DemoSpringbootApplication`：启动类，项目名+Application
  - main 方法启动整个项目，位于 `src/main/java/com.study.demo` 包中，我们随后写的代码，如 Constroller 都要在这个包，或其子包中；启动类不用改，也别挪到别的包中去
  - 类上面有一个注解 `@SpringBootApplication`，说明这是一个 Spring Boot 程序
  - main 方法中只有一行 `SpringApplication.run(DemoSpringbootApplication.class, args)`，启动整个项目
- `src/main/resources`
  - static：放静态文件，图片、网页、CSS 这些
  - templates：放模板，后端自己生成页面的时候用
  - application.properties：项目的配置文件
    - 目前只有一行，spring.application.name，项目的名字
    - 以后改端口、连数据库，都写在这里
- `.mvn/wrapper`，电脑上没装 maven 也能构建（btw：我们目前用自己的 maven，不用管他）

- `pom.xml`：

```xml
<!-- 继承于父工程 spring-boot-starter-parent_4.2.1 -->
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>4.2.1</version>
    <relativePath/> <!-- lookup parent from repository -->
</parent>

<!-- 自己项目的坐标 -->
<groupId>com.study</groupId>
<artifactId>demo-springboot</artifactId>
<version>0.0.1-SNAPSHOT</version>
<name>demo-springboot</name>
<description>demo-springboot</description>

<!-- 这几个空标签，发布项目才用得上，目前学习阶段，删掉也没关系 -->
<url/>
<licenses>
    <license/>
</licenses>
<developers>
    <developer/>
</developers>
<scm>
    <connection/>
    <developerConnection/>
    <tag/>
    <url/>
</scm>

<!-- 向导里选择的 java 版本 -->
<properties>
    <java.version>21</java.version>
</properties>

<!-- 第一个 webmvc 依赖即向导里勾选的 Spring Web、test 那个测试用；两者都没写版本号，继承于父工程-->
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-webmvc</artifactId>
    </dependency>

    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-webmvc-test</artifactId>
        <scope>test</scope>
    </dependency>
</dependencies>

<!-- 打包插件，随后部署时用 -->
<build>
    <plugins>
        <plugin>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-maven-plugin</artifactId>
        </plugin>
    </plugins>
</build>
```

父工程管着几百个依赖的版本：

- ctrl 跟进 parent/artifactId 里的 spring-boot-starter-parent，进入它的 pom 文件

其中 properties 中 java.version 是 17，我们项目里写的 21，把它覆盖了

![image-20261221201542934](0x0D-SpringBoot%E7%9A%84%E9%A1%B9%E7%9B%AE%E7%BB%93%E6%9E%84/image-20261221201542934.png)

- 继续跟进 parent/artifactId 里的 spring-boot-dependencies

这里面 properties 中，一行一个版本号

通过 dependencyManagement 管着几百个依赖

所以，Spring Boot 不用写依赖，其在父工程中都是挑选好的，不会打架冲突

> 像 Spring Boot 2.x，有些包名以 javax 开头
>
> 比如处理请求的 HttpServletRequest，`javax.servlet.http.HttpServletRequest`
>
> 从 Spring Boot 3 开始，变成 `jakarta.servlet.http.HttpServletRequest`
>
> 所以，注意将 javax 换成 jakarta 进行尝试