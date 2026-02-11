package org.study.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.study.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    boolean existsById(Long id);

}
