package org.study.service.imp;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.study.kafka.dto.MessageDto;
import org.study.sender.MessageSender;
import org.study.service.MessageService;

/**
 * Реализация сервиса отправки сообщений по электронной почте.
 */
@Service
@RequiredArgsConstructor
public class EmailMessageService implements MessageService {

    private final MessageSender messageSender;

    /**
     * Отправляет email-сообщение на основе переданных данных.
     *
     * @param dto данные сообщения
     */
    @Override
    public void sendMessage(MessageDto dto) {
        messageSender.sendMessage(dto.getEmail(), dto.getSubject(), dto.getMessage());
    }
}
