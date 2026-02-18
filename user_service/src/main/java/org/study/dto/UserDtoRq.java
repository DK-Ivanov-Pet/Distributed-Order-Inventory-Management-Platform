package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.study.entity.util.UserRole;

/**
 * DTO запроса на создание пользователя.
 */
@Data
@AllArgsConstructor
public class UserDtoRq {
    private String name;
    private String email;
    private UserRole role;
}
