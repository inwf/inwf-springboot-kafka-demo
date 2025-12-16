package com.example.demo.listener;

import com.example.demo.pojo.User;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class MyKafkaListener {

    @Autowired
    private ObjectMapper objectMapper;

    @KafkaListener(topics = "test")
    public void listen(String message) throws Exception {
        User user = objectMapper.readValue(message, User.class); // JSON字符串转对象
        System.out.println(user.toString());
    }
}
