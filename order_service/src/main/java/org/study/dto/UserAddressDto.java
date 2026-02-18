package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO с адресной информацией пользователя.
 */
@Data
@AllArgsConstructor
public class UserAddressDto {
    private String addressLine;
    private String city;
    private String country;
    private String postalCode;
}
