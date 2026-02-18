package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO с основной информацией о пользователе.
 */
@Data
@AllArgsConstructor
public class UserInfoDto {
    private String name;
    private String email;
}
