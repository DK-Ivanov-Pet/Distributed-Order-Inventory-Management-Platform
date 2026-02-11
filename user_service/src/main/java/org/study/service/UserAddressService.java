package org.study.service;

import org.study.dto.UserAddressDtoRq;
import org.study.dto.UserAddressDtoRs;

import java.util.List;

public interface UserAddressService {

    UserAddressDtoRs add(UserAddressDtoRq dto);

    void delete(long id);

    List<UserAddressDtoRs> getAllByUserId(long id);

    UserAddressDtoRs getDefaultAddressByUserId(long id);
}
