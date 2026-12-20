



#### 构建一个 Spring Boot 项目

##### 方法一：

1. 填项目信息

![image-20261220125629722](0x0B-%E5%9C%A8IDEA%E6%96%B0%E5%BB%BASpringBoot%E9%A1%B9%E7%9B%AE/image-20261220125629722.png)

Artifact 工作，跟着项目名走

Package name 软件包名称，是项目的包名

注意 JDK 与 java 版本一致

Packaging 打包方式选择 Jar

2. 版本依赖

![image-20261220125714994](0x0B-%E5%9C%A8IDEA%E6%96%B0%E5%BB%BASpringBoot%E9%A1%B9%E7%9B%AE/image-20261220125714994.png)

Spring Boot 的版本

带 SNAPSHOT、M 的不选，前者是快照版，后者是里程碑版，都还没正式发布，不选

选择不带括号的、最新的那个 4.2.1，也即默认选定的

作为 HelloSpringBoot 项目，依赖只选择 Web\Spring Web 即可



刚进去的时候，遇到大大的报错，怀疑是 IDEA 的 maven 设置问题

去 `文件 | 设置 | 构建、执行、部署 | 构建工具 | Maven` 中查看，确如此，按之前的思路修正后即可

随后点击应用，待加载结束后，项目即正常构建成功

##### 方法二：

[Spring Initializr](https://start.spring.io/)

![image-20261220131204665](0x0B-%E5%9C%A8IDEA%E6%96%B0%E5%BB%BASpringBoot%E9%A1%B9%E7%9B%AE/image-20261220131204665.png)

GENERATE 得到一个压缩包，解压后用 IDEA 打开，即完成项目构建



#### 创建项目失败的几个情况

1. 连不上 start.spring.io
   1. 浏览器打开 start.spring.io，生成 zip，再用 IDEA 打开
   2. 把 Server URL 换成国内镜像站
      1. start.aliyun.com（注意 SpringBoot、java 的最高版本限制）
2. 项目建好了，pom.xml 一片红，右下角一直在下载最后失败
   1. 多半 maven 没配好，也是刚刚我遇到的情况
   2. 改好设置还是失败，删 .lastUpdated，刷新
3. Spring Boot 和 JDK 版本对不上
   1. Spring Boot 4 至少要 JDK 17；装新的 JDK，在 Project Structure 里，更改项目的 SDK