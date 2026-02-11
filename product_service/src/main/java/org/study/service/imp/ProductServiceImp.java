package org.study.service.imp;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.study.dto.ProductDtoRq;
import org.study.dto.ProductDtoRs;
import org.study.entity.Product;
import org.study.mapper.ProductMapper;
import org.study.repository.ProductRepository;
import org.study.service.ProductService;
import org.study.util.exception.ProductNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImp implements ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    @Override
    @Transactional
    public ProductDtoRs create(ProductDtoRq dtoRq) {
        Product product = mapper.toEntity(dtoRq);
        repository.save(product);
        return mapper.toDto(product);
    }

    @Override
    @Transactional
    public void delete(long id) {
        if (!repository.existsById(id)) {
            throw new ProductNotFoundException();
        }
        repository.deleteById(id);
    }

    @Override
    public List<ProductDtoRs> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public Product findById(long id) {
        return repository.findById(id)
                .orElseThrow(ProductNotFoundException::new);
    }
}
