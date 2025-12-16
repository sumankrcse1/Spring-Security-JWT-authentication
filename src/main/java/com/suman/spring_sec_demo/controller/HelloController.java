package com.suman.spring_sec_demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String greet(){
        return "Hello world";
    }

    @GetMapping("/about")
    public String about(HttpServletRequest request){
        return "Suman"+request.getSession().getId();
    }
}
