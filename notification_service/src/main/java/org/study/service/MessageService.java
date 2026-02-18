package org.study.service;

import org.study.kafka.dto.MessageDto;

/**
 * Интерфейс сервиса отправки сообщений.
 * Определяет контракт для реализации отправки уведомлений.
 */
public interface MessageService {

    /**
     * Отправляет сообщение.
     *
     * @param dto данные сообщения
     */
    void sendMessage(MessageDto dto);
}
