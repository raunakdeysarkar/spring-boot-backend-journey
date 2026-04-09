package com.example.demo;

import java.util.HashMap;
import java.util.Map;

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
    public MessageResponse hello(@PathVariable String name) 
    {
    return new MessageResponse("Hello " + name);
    }

    @PostMapping("/test")
    public Map<String, String> test(@RequestBody Map<String, String> data) 
    {
    return data;
    }

    @GetMapping("/test")
    public Map<String, String> testGet() 
    {
    Map<String, String> data = new HashMap<>();
    data.put("message", "GET is working");
    return data;
    }
}