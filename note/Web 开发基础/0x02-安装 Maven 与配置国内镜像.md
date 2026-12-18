

https://maven.apache.org/download.cgi



选择 3.9.16 以上版本的 maven 进行下载，若干选项中，选择 `Binary zip archive`

![image-20261218204405981](0x02-%E5%AE%89%E8%A3%85%20Maven%20%E4%B8%8E%E9%85%8D%E7%BD%AE%E5%9B%BD%E5%86%85%E9%95%9C%E5%83%8F/image-20261218204405981.png)



配置环境变量

1. 新建 `MAVEN_HOME`
   1. `MAVEN_HOME:F:\Compilers\apache-maven-3.10.3`
2. 编辑 `Path`
   1. `%MAVEN_HOME%\bin`

3. 检查
   1. `mvn -v`

> maven 靠 JAVA_HOME 或 Path 找 Java：JDK 一定要先装好





配置镜像

1. 配置本地仓库

```
# ~\apache-maven-3.10.3\conf\settings.xml
<localRepository>/path/to/local/repo</localRepository>
-->
<localRepository>F:\Compilers\apache-maven-3.10.3\maven-repository</localRepository>
<!-- interactiveMode
```

2. 配置镜像

```
# ~\apache-maven-3.10.3\conf\settings.xml
<mirrors>
    <mirror>
		  <id>aliyunmaven</id>
		  <mirrorOf>*</mirrorOf>
		  <name>阿里云公共仓库</name>
		  <url>https://maven.aliyun.com/repository/public</url>
	  </mirror>
</mirrors>
```

![image-20261218205353208](0x02-%E5%AE%89%E8%A3%85%20Maven%20%E4%B8%8E%E9%85%8D%E7%BD%AE%E5%9B%BD%E5%86%85%E9%95%9C%E5%83%8F/image-20261218205353208.png)







