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

/**
 * Реализация сервиса управления пользователями.
 */
@Service
@RequiredArgsConstructor
public class UserServiceImp implements UserService {
    private final UserRepository repository;
    private final UserMapper mapper;

    /**
     * Создаёт нового пользователя.
     *
     * @param dto данные пользователя
     * @return созданный пользователь
     */
    @Transactional
    public UserDtoRs add(UserDtoRq dto) {
        UserEntity user = mapper.toEntity(dto);
        repository.save(user);
        return mapper.toDtoRs(user);
    }

    /**
     * Удаляет пользователя.
     *
     * @param id идентификатор пользователя
     * @throws UserNotFoundException если пользователь не найден
     */
    @Transactional
    public void delete(long id) {
        if (!existsById(id)) {
            throw new UserNotFoundException();
        }
        repository.deleteById(id);
    }

    /**
     * Возвращает список всех пользователей.
     *
     * @return список пользователей
     */
    public List<UserDtoRs> findAll() {
        return repository.findAll().stream().map(mapper::toDtoRs).toList();
    }

    /**
     * Возвращает пользователя по идентификатору.
     *
     * @param id идентификатор пользователя
     * @return пользователь
     * @throws UserNotFoundException если пользователь не найден
     */
    @Override
    public UserDtoRs findById(long id) {
        return mapper.toDtoRs(repository.findById(id).orElseThrow(UserNotFoundException::new));
    }

    /**
     * Проверяет существование пользователя.
     *
     * @param id идентификатор пользователя
     * @return true если пользователь существует
     */
    @Override
    public boolean existsById(long id) {
        return repository.existsById(id);
    }
}
