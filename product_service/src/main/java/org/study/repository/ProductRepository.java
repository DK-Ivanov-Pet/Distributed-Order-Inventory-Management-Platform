package org.study.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.study.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsById(long id);
}
