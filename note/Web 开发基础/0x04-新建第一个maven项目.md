

![image-20261218211726952](0x04-%E6%96%B0%E5%BB%BA%E7%AC%AC%E4%B8%80%E4%B8%AAmaven%E9%A1%B9%E7%9B%AE/image-20261218211726952.png)



> 刚创建好项目进去，发现报错：`读取文件 C:/Users/zigyr/Desktop/b站网课/SpringBoot零基础入门-BV1nrsq6TEp2/code/pom.xml 时出错`
>
> 怀疑是中文路径，但最后用 `.\mvn -f "C:/Users/zigyr/Desktop/b站网课/SpringBoot零基础入门-BV1nrsq6TEp2/code/pom.xml" validate` 检查发现是之前配置 maven 的 cconf\settings.xml 时，缺少了闭合斜杠
>
> 命令响应如下：
>
> ```shell
> PS F:\Compilers\apache-maven-3.10.3\bin> .\mvn -f "C:/Users/zigyr/Desktop/b站网课/SpringBoot零基础入门-BV1nrsq6TEp2/code/pom.xml" validate
> [ERROR] Error executing Maven.
> [ERROR] 1 problem was encountered while building the effective settings
> [FATAL] Non-parseable settings F:\Compilers\apache-maven-3.10.3\conf\settings.xml: TEXT must be immediately followed by END_TAG and 
> not START_TAG (position: START_TAG seen ...<url>https://maven.aliyun.com/repository/public<url>... @164:57)  @ F:\Compilers\apache-maven-3.10.3\conf\settings.xml, line 164, column 57
> ```





Hello MAVEN`：

1. 新建文件 `HelloWorld.java` 于 `/src/main/java/com.study(软件包)` 中

2. 编写代码：

   ```java
   package com.study;
   
   public class HelloWorld {
       public static void main(String[] args) {
           System.out.println("Hello MAVEN");
       }
   }
   
   ```

![image-20261218212512871](0x04-%E6%96%B0%E5%BB%BA%E7%AC%AC%E4%B8%80%E4%B8%AAmaven%E9%A1%B9%E7%9B%AE/image-20261218212512871.png)





MAVEN 规定的目录结构

- `src/main/java` Java 源代码
- `src/main/resources` 配置文件，比如 Spring Boot 的 application.properties
- `src/test/java` 测试代码
- `pom.xml` 项目的配置文件
- `target` 编译的结果





`pom.xml`：

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd"> # project 后一长串是格式说明，不用管
    <modelVersion>4.0.0</modelVersion>        # pom 文件格式的版本，固定这么写

    # 项目自己的坐标
    <groupId>com.study</groupId>
    <artifactId>maven-demo</artifactId>
    <version>1.0-SNAPSHOT</version>

    # 属性
    <properties>
        <maven.compiler.source>21</maven.compiler.source> # 源码版本
        <maven.compiler.target>21</maven.compiler.target> # 编译版本
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding> # 文件编码
    </properties>

    # 以后加依赖加插件，都写在 project 中
</project>
```



坐标 = `groupId + artifactId + version`

一个库在 MAVEN 世界里的地址，靠该坐标就能找到唯一一个 jar 包

- groupId，组织：一般是这个组织的域名倒过来写
- artifactId，项目
- version，版本
  - SNAPSHOT，快照；带 SNAPSHOT，是还在开发的版本
  - 开发完，正是发布的版本，就把 SNAPSHOT 去掉，就叫做 release 版本