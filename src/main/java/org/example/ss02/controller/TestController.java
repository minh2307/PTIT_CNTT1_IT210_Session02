package org.example.ss02.controller;

import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
@RequestMapping
public class TestController {
    @GetMapping("/test")
    public String test() {
        return "test";
    }

//    @RequestMapping(value = "/test", method = RequestMethod.GET)
//    public String test(){
//        return "test";
//    }

}