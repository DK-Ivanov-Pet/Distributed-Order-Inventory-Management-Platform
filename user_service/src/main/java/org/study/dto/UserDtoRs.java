package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.study.entity.util.UserRole;

import java.time.Instant;

/**
 * DTO ответа пользователя.
 */
@Data
@AllArgsConstructor
public class UserDtoRs {
    private long id;
    private String name;
    private String email;
    private UserRole role;
    private Instant createdAt;
}
