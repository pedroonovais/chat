package br.com.fiap.chat.chat;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ChatMessageSender {

    private final RabbitTemplate rabbitTemplate;
    private final String queueName;

    public ChatMessageSender(
            RabbitTemplate rabbitTemplate,
            @Value("${chat.queue}") String queueName
    ) {
        this.rabbitTemplate = rabbitTemplate;
        this.queueName = queueName;
    }

    public void sendMessage(String message) {
        rabbitTemplate.convertAndSend(queueName, message);
    }
}
