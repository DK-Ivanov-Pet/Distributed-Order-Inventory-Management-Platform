package org.study.kafka.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO для передачи данных сообщения.
 * Используется при отправке через REST и Kafka.
 */
@Data
@NoArgsConstructor
public class MessageDto {
    private String email;
    private String subject;
    private String message;
}
