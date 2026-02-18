package org.study.hateoas.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.hateoas.RepresentationModel;
import org.study.dto.UserAddressDtoRs;

/**
 * HATEOAS-модель адреса пользователя.
 */
@Getter
@Setter
public class UserAddressModel extends RepresentationModel<UserAddressModel> {

    private long id;
    private long userId;
    private String addressLine;
    private String city;
    private String postalCode;
    private String country;

    public UserAddressModel(UserAddressDtoRs dto) {
        this.id = dto.getId();
        this.userId = dto.getUserId();
        this.addressLine = dto.getAddressLine();
        this.city = dto.getCity();
        this.postalCode = dto.getPostalCode();
        this.country = dto.getCountry();
    }
}
