package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController 
{

    @GetMapping("/")
    public String home() 
    {
        return "Server is running";
    }

    @GetMapping("/hello/{name}")
    public String hello(@PathVariable String name) 
    {
        return "Hello " + name;
    }

    @PostMapping("/test")
    public String test(@RequestBody String data) 
    {
        return "Received: " + data;
    }
}