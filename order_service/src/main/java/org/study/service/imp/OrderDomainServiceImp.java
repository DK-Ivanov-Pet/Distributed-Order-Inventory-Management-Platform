package org.study.service.imp;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.study.dto.OrderDtoRq;
import org.study.dto.OrderDtoRs;
import org.study.entity.Order;
import org.study.mapper.OrderMapper;
import org.study.repository.OrderRepository;
import org.study.service.OrderDomainService;
import org.study.util.exception.OrderNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderDomainServiceImp implements OrderDomainService {

    private final OrderRepository repository;
    private final OrderMapper mapper;

    @Override
    public OrderDtoRs save(Order order) {
        repository.save(order);
        return mapper.toDto(order);
    }

    @Override
    public Order findById(long id) {
        return repository.findByIdWithItems(id)
                        .orElseThrow(OrderNotFoundException::new);
    }

    @Override
    public List<OrderDtoRs> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }

}
