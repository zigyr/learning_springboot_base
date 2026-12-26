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
