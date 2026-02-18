package org.study.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

/**
 * Конфигурация Kafka-топика для событий заказов.
 */
@Configuration
public class KafkaTopicConfig {

    @Value("${app.kafka.order-topic}")
    private String topicName;

    /**
     * Создает топик для заказов.
     *
     * @return объект NewTopic
     */
    @Bean
    public NewTopic orderTopic() {
        return TopicBuilder.name(topicName)
                .partitions(2)
                .replicas(1)
                .build();
    }
}
