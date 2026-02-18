package org.study.kafka.listener;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.study.kafka.dto.MessageDto;
import org.study.service.MessageService;

/**
 * Kafka-слушатель для обработки событий из топика order-events.
 * При получении сообщения инициирует его отправку.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MessageListener {

    private final MessageService messageService;


    /**
     * Обрабатывает входящее сообщение из Kafka.
     *
     * @param message данные сообщения
     */
    @KafkaListener(topics = "order-events")
    public void listen(MessageDto message) {
        messageService.sendMessage(message);
    }
}
