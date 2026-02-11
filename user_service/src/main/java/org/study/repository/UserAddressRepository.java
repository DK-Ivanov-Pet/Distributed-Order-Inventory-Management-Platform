package org.study.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.study.entity.UserAddress;

import java.util.List;
import java.util.Optional;

public interface UserAddressRepository extends JpaRepository<UserAddress, Long> {

    List<UserAddress> findAllByUser_Id(long userId);

    boolean existsById(Long id);

    @Modifying
    @Transactional(value = Transactional.TxType.REQUIRED)
    @Query("UPDATE UserAddress ua SET ua.isDefault = false WHERE ua.user.id = :userId")
    void resetDefaultByUserId(@Param("userId") long userId);

    Optional<UserAddress> findFirstByUserIdAndIsDefaultTrue(long userId);

}
