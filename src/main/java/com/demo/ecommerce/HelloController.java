package com.demo.ecommerce;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HelloController {
    @GetMapping("")
    public String home(){
        return "Spring Boot đang chạy thành công";
    }
    @GetMapping("/test")
    public String test(){
        return "test endpoint hoạt động";
    }
}
