package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO запроса на создание адреса пользователя.
 */
@Data
@AllArgsConstructor
public class UserAddressDtoRq {
    private long userId;
    private String addressLine;
    private String city;
    private String postalCode;
    private String country;
}
