package com.example.springbootrabbitmqdemo.consumer;

import com.example.springbootrabbitmqdemo.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class MessageJsonConsumer {
    private final static Logger LOGGER = LoggerFactory.getLogger(MessageJsonConsumer.class);

    @RabbitListener(queues = "${rabbitmq.queue.json.name}")
    public void consumeJsonMessage(User user) {
        LOGGER.info("Received JSON message -> {}", user.toString());
    }
}
