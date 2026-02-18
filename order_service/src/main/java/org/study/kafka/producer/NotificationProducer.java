package org.study.kafka.producer;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.study.kafka.dto.MessageDto;

/**
 * Kafka-продюсер для отправки уведомлений.
 * Публикует сообщения в топик заказов.
 */
@Component
@RequiredArgsConstructor
public class NotificationProducer {

    private final KafkaTemplate<String, MessageDto> kafkaTemplate;

    @Value("${app.kafka.order-topic}")
    private String orderTopic;

    /**
     * Отправляет сообщение в Kafka.
     *
     * @param message данные сообщения
     */
    public void send(MessageDto message) {
        kafkaTemplate.send(orderTopic, message.getSubject(), message);
    }
}
