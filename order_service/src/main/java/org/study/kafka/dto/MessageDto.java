package org.study.kafka.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO для отправки уведомлений через Kafka.
 */
@Data
@AllArgsConstructor
public class MessageDto {
    private String email;
    private String subject;
    private String message;
}
