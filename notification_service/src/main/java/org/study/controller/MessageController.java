package org.study.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.study.kafka.dto.MessageDto;
import org.study.service.MessageService;

/**
 * REST-контроллер для отправки сообщений.
 * Обрабатывает HTTP-запросы на отправку email-сообщений.
 */
@RestController
@RequestMapping("/messages")
@RequiredArgsConstructor
public class MessageController {

    private static final String SUCCESSFULLY_MESSAGE_SEND_TEXT = "Message successfully sent to %s";

    private final MessageService messageService;

    /**
     * Отправляет сообщение по указанным в DTO данным.
     *
     * @param dto данные сообщения
     * @return строка с подтверждением успешной отправки
     */
    @PostMapping
    public ResponseEntity<String> send(@RequestBody MessageDto dto) {
        messageService.sendMessage(dto);
        return ResponseEntity.status(HttpStatus.OK)
                .body(SUCCESSFULLY_MESSAGE_SEND_TEXT.formatted(dto.getEmail()));
    }
}
