package org.study.service.imp;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.study.dto.UserDtoRq;
import org.study.dto.UserDtoRs;
import org.study.entity.UserEntity;
import org.study.mapper.UserMapper;
import org.study.repository.UserRepository;
import org.study.service.UserService;
import org.study.util.exception.web.UserNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImp implements UserService {
    private final UserRepository repository;
    private final UserMapper mapper;

    @Transactional
    public UserDtoRs add(UserDtoRq dto) {
        UserEntity user = mapper.toEntity(dto);
        repository.save(user);
        return mapper.toDtoRs(user);
    }

    @Transactional
    public void delete(long id) {
        if (!existsById(id)) {
            throw new UserNotFoundException();
        }
        repository.deleteById(id);
    }

    public List<UserDtoRs> findAll() {
        return repository.findAll().stream().map(mapper::toDtoRs).toList();
    }

    @Override
    public UserDtoRs findById(long id) {
        return mapper.toDtoRs(repository.findById(id).orElseThrow(UserNotFoundException::new));
    }

    @Override
    public boolean existsById(long id) {
        return repository.existsById(id);
    }

}
