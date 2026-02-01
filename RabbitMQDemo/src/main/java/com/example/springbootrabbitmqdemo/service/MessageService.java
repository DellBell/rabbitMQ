package com.example.springbootrabbitmqdemo.service;

import com.example.springbootrabbitmqdemo.dto.User;
import com.example.springbootrabbitmqdemo.model.Message;
import com.example.springbootrabbitmqdemo.publisher.MessageJsonProducer;
import com.example.springbootrabbitmqdemo.publisher.MessageProducer;
import org.springframework.stereotype.Service;

@Service
public class MessageService {

    private final MessageProducer producer;
    private final MessageJsonProducer jsonProducer;

    public MessageService(MessageProducer producer, MessageJsonProducer jsonProducer) {
        this.producer = producer;
        this.jsonProducer = jsonProducer;
    }

    public void sendText(Message message) {
        // Other business logic here
        producer.sendMessage(message);
    }

    public void sendJson(User user) {
        jsonProducer.sendJsonMessage(user);
    }
}