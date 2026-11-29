package com.chwenio.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/books")
public class BookController {

    @Value("${country}")
    private String country1;

    @Autowired
    private Environment env;

    @GetMapping
    public String getById(){
        System.out.println("hello world");
        System.out.println(country1);
        System.out.println(env.getProperty("country"));
        return "yes";
    }
}
