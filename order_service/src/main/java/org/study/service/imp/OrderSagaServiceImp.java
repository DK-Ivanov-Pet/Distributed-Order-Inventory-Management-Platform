package org.study.service.imp;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.study.entity.Order;
import org.study.entity.OrderSaga;
import org.study.entity.util.OrderSagaStatus;
import org.study.repository.OrderSagaRepository;
import org.study.service.OrderSagaService;
import org.study.util.exception.OrderSagaNotFoundException;

@Service
@RequiredArgsConstructor
public class OrderSagaServiceImp implements OrderSagaService {

    private final OrderSagaRepository repository;


    @Override
    @Transactional(value = Transactional.TxType.REQUIRED)
    public void create(Order order) {
        OrderSaga saga = new OrderSaga(order);
        repository.save(saga);
    }

    @Override
    public OrderSaga findByOrder(Order order) {
        return repository.findByOrder(order);
    }

    @Override
    public void changeStatusByOrder(OrderSagaStatus status, Order order) {
        int success = repository.changeStatusByOrder(status, order);
        if (success == 0) {
            throw new OrderSagaNotFoundException();
        }
    }
}
