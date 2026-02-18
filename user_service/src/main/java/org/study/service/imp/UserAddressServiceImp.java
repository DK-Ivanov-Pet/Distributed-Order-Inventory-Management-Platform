package org.study.service.imp;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.study.dto.UserAddressDtoRq;
import org.study.dto.UserAddressDtoRs;
import org.study.entity.UserAddress;
import org.study.mapper.UserAddressMapper;
import org.study.repository.UserAddressRepository;
import org.study.service.UserAddressService;
import org.study.service.UserService;
import org.study.util.exception.web.AddressNotFoundException;
import org.study.util.exception.web.UserNotFoundException;

import java.util.List;

/**
 * Реализация сервиса управления адресами пользователей.
 */
@Service
@RequiredArgsConstructor
public class UserAddressServiceImp implements UserAddressService {

    private final UserAddressRepository repository;
    private final UserService userService;
    private final UserAddressMapper mapper;

    /**
     * Добавляет новый адрес пользователю.
     * Перед сохранением сбрасывает текущий адрес по умолчанию.
     *
     * @param dto данные адреса
     * @return сохранённый адрес
     * @throws UserNotFoundException если пользователь не найден
     */
    @Transactional
    public UserAddressDtoRs add(UserAddressDtoRq dto) {
        if (!userService.existsById(dto.getUserId())) {
            throw new UserNotFoundException();
        }

        repository.resetDefaultByUserId(dto.getUserId());

        UserAddress entity = mapper.toEntity(dto);
        repository.save(entity);

        return mapper.toDto(entity);
    }

    /**
     * Удаляет адрес по идентификатору.
     *
     * @param id идентификатор адреса
     * @throws AddressNotFoundException если адрес не найден
     */
    @Transactional
    public void delete(long id) {
        if (!repository.existsById(id)) {
            throw new AddressNotFoundException();
        }

        repository.deleteById(id);
    }

    /**
     * Возвращает все адреса пользователя.
     *
     * @param id идентификатор пользователя
     * @return список адресов
     */
    public List<UserAddressDtoRs> getAllByUserId(long id) {
        return repository.findAllByUser_Id(id).stream().map(mapper::toDto).toList();
    }

    /**
     * Возвращает адрес пользователя по умолчанию.
     *
     * @param id идентификатор пользователя
     * @return адрес по умолчанию
     * @throws AddressNotFoundException если адрес не найден
     */
    public UserAddressDtoRs getDefaultAddressByUserId(long id) {
        return mapper.toDto(
                repository.findFirstByUserIdAndIsDefaultTrue(id)
                        .orElseThrow(AddressNotFoundException::new)
        );
    }
}
