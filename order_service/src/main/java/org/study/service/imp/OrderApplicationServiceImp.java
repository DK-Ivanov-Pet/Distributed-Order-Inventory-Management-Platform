package org.study.service.imp;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.study.dto.OrderDtoRq;
import org.study.dto.OrderDtoRs;
import org.study.dto.OrderItemDtoRq;
import org.study.dto.UserAddressDto;
import org.study.entity.Order;
import org.study.entity.OrderItem;
import org.study.entity.OrderSaga;
import org.study.entity.util.EventType;
import org.study.entity.util.OrderSagaStatus;
import org.study.entity.util.OrderStatus;
import org.study.grpc.client.InventoryGrpcClient;
import org.study.grpc.client.ProductGrpcClient;
import org.study.grpc.client.UserGrpcClient;
import org.study.grpc.product.ProductResponse;
import org.study.mapper.OrderMapper;
import org.study.mapper.UserAddressMapper;
import org.study.service.OrderApplicationService;
import org.study.service.OrderDomainService;
import org.study.service.OrderEventService;
import org.study.service.OrderSagaService;
import org.study.util.exception.OutOfItemException;
import org.study.util.exception.UserNotFoundException;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderApplicationServiceImp implements OrderApplicationService {

    private final OrderDomainService orderDomainService;
    private final OrderSagaService orderSagaService;
    private final OrderEventService orderEventService;
    private final UserGrpcClient userGrpcClient;
    private final ProductGrpcClient productGrpcClient;
    private final InventoryGrpcClient inventoryGrpcClient;
    private final UserAddressMapper userAddressMapper;
    private final OrderMapper orderMapper;

    @Override
    @Transactional
    public OrderDtoRs create(OrderDtoRq dto) {
        if (!userGrpcClient.userExists(dto.getCustomerId())) {
            throw new UserNotFoundException();
        }

        Order order = orderMapper.toEntity(dto);

        dto.getItems().stream()
                .map(this::toOrderItem)
                .forEach(order::addItem);
        order.setTotalAmount(
                order.getItems().stream()
                        .map(OrderItem::getTotalPrice)
                        .reduce(BigDecimal::add)
                        .orElse(BigDecimal.ZERO)
        );

        OrderDtoRs dtoRs = orderDomainService.save(order);


        orderSagaService.create(order);

        orderEventService.create(
                order,
                EventType.ORDER_CREATED,
                "Order for customer id %s, with items %s created!".formatted(dto.getCustomerId(), order.getItems())
        );

        List<Boolean> failedResults = order.getItems().stream()
                .map(item -> inventoryGrpcClient.reserveItem(item.getProductId(), order.getId(), item.getQuantity()))
                .filter(aBoolean -> aBoolean.equals(false))
                .toList();

        if (!failedResults.isEmpty()) {
            orderSagaService.changeStatusByOrder(OrderSagaStatus.FAILED, order);
            inventoryGrpcClient.cancelReservation(order.getId());
            throw new OutOfItemException();
        }

        UserAddressDto address = userAddressMapper.toDto(
                userGrpcClient.getDefaultUserAddress(dto.getCustomerId())
        );
        dtoRs.setAddress(address);

        return dtoRs;
    }

    private OrderItem toOrderItem(OrderItemDtoRq dtoRq) {
        ProductResponse productInfo = productGrpcClient.getProductInfo(dtoRq.getProductId());

        return new OrderItem(
                dtoRq.getProductId(),
                productInfo.getName(),
                new BigDecimal(productInfo.getPrice()),
                dtoRq.getQuantity()
        );
    }

    @Override
    public OrderDtoRs findById(long id) {
        return orderMapper.toDto(orderDomainService.findById(id));
    }

    @Override
    public List<OrderDtoRs> findAll() {
        return orderDomainService.findAll();
    }

    @Override
    public void cancelById(long id) {
        Order order = orderDomainService.findById(id);

        order.setStatus(OrderStatus.CANCELLED);
        order.setCancelledAt(Instant.now());
        order.setCancellationReason("Отмена клиентом");

        orderDomainService.save(order);

        orderEventService.create(
                order,
                EventType.ORDER_CANCELLED,
                "Отмена заказа: %s".formatted(order.getId())
        );

        inventoryGrpcClient.cancelReservation(id);
    }
}
