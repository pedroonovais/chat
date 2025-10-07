package br.com.fiap.chat.chat;

import lombok.Getter;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
@Getter
public class ChatMessageReceiver {

    private final List<String> messages = new CopyOnWriteArrayList<>();

    private static final int MAX_MESSAGES = 1000;

    @RabbitListener(queues = "${chat.queue}")
    public void receiveMessage(String message) {
        messages.add(message);
        if (messages.size() > MAX_MESSAGES) {
            messages.remove(0);
        }
    }
}
