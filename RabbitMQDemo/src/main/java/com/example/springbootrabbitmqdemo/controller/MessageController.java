package com.example.springbootrabbitmqdemo.controller;

import com.example.springbootrabbitmqdemo.dto.User;
import com.example.springbootrabbitmqdemo.model.Message;
import com.example.springbootrabbitmqdemo.service.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/messages")
public class MessageController {

    private final MessageService service;

    public MessageController(MessageService service) {
        this.service = service;
    }

    // localhost:8080/api/v1/messages/text
    @PostMapping("/text")
    public ResponseEntity<String> sendMessage(@RequestBody Message message) {
        service.sendText(message);
        return ResponseEntity.ok("Message sent to Rabbit MQ: " + message.getContent());
    }

    // localhost:8080/api/v1/messages/json
    @PostMapping("/json")
    public ResponseEntity<String> sendJsonMessage(@RequestBody User user) {
        service.sendJson(user);
        return ResponseEntity.ok("Json message sent to Rabbit MQ: " + user.toString());
    }
}