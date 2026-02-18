package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO ответа адреса пользователя.
 */
@Data
@AllArgsConstructor
public class UserAddressDtoRs {
    private long id;
    private long userId;
    private String addressLine;
    private String city;
    private String postalCode;
    private String country;
}
