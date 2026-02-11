package org.study.service;

import org.jspecify.annotations.Nullable;
import org.study.dto.UserDtoRq;
import org.study.dto.UserDtoRs;

import java.util.List;

public interface UserService {

    UserDtoRs add(UserDtoRq dto);

    public void delete(long id);

    public List<UserDtoRs> findAll();

    UserDtoRs findById(long id);

    boolean existsById(long id);
}
