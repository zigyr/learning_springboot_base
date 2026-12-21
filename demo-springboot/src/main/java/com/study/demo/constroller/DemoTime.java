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
