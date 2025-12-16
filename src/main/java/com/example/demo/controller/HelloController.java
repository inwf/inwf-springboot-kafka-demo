package com.example.demo.controller;

import com.example.demo.pojo.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @GetMapping("/hello")
    public String hello() throws Exception {
        User user = new User("jack", 18);
        kafkaTemplate.send("test", objectMapper.writeValueAsString(user)); // 对象转JSON字符串
        return "hello " + user.getName();
    }
}