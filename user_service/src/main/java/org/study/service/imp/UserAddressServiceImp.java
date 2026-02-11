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

@Service
@RequiredArgsConstructor
public class UserAddressServiceImp implements UserAddressService {

    private final UserAddressRepository repository;
    private final UserService userService;
    private final UserAddressMapper mapper;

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

    @Transactional
    public void delete(long id) {
        if (!repository.existsById(id)) {
            throw new AddressNotFoundException();
        }

        repository.deleteById(id);
    }

    public List<UserAddressDtoRs> getAllByUserId(long id) {
        return repository.findAllByUser_Id(id).stream().map(mapper::toDto).toList();
    }

    public UserAddressDtoRs getDefaultAddressByUserId(long id) {
        return mapper.toDto(
                repository.findFirstByUserIdAndIsDefaultTrue(id)
                        .orElseThrow(AddressNotFoundException::new)
        );
    }
}
