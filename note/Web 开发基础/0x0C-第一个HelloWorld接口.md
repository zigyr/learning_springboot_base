



一个所谓的接口，其实就是若干 Constroller（`@RestController`、`@RequestMapping("/path")`） 注解的函数



Constroller 是什么：

控制器，在 Spring Boot 里，接收浏览器请求的类



MVP：

1. 在**启动类的包**里面新建 package，名字命名为 controller（名字而已，并非固定要求为 constroller，但见名知意的话，还是以 constroller 为最佳实践）
2. 于该 package 中新建 Java 类 HelloConstroller：

```java
package com.study.demo.constroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @RequestMapping("/hello")
    public String hello(){
        return "Hello Spring Boot";
    }
}
```

3. 同理，/time 接口返回时间：

```java
package com.study.demo.constroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class DemoTime {

    @RequestMapping("/time")
    public String time(){
        return LocalDateTime.now().toString();
    }
}
```

4. 随后，启动或重启 DemoSpringbootApplication 即可![image-20261221193607545](0x0C-%E7%AC%AC%E4%B8%80%E4%B8%AAHelloWorld%E6%8E%A5%E5%8F%A3/image-20261221193607545.png)![image-20261221193920794](0x0C-%E7%AC%AC%E4%B8%80%E4%B8%AAHelloWorld%E6%8E%A5%E5%8F%A3/image-20261221193920794.png)