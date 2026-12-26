



Constroller，专门接收请求的类，其代码常放在 constroller 包里

![image-20261226130504758](0x13-Controller/image-20261226130504758.png)





sop：

于 `src/main/java/com.study.demo/constroller` 中新建 `CousreConstroller`，用于处理课程相关请求：

```java
package com.study.demo.constroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {

    @RequestMapping("/courses")
    public String list(){
        return "课程列表";
    }

    @RequestMapping("/courses/hot")
    public String hot(){
        return "热门课程：Spring Boot 项目实战";
    }
}
```

![image-20261226130943927](0x13-Controller/image-20261226130943927.png)

用 apifox 测试：

![image-20261226131122588](0x13-Controller/image-20261226131122588.png)