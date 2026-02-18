package org.study.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.study.entity.Product;

/**
 * Репозиторий для агрегата Product.
 */
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Проверяет существование продукта по id.
     *
     * @param id идентификатор
     * @return true если существует
     */
    boolean existsById(long id);
}
