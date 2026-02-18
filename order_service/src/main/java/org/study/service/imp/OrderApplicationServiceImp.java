package org.study.service.imp;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.study.dto.OrderDtoRq;
import org.study.dto.OrderDtoRs;
import org.study.dto.OrderItemDtoRq;
import org.study.dto.UserAddressDto;
import org.study.dto.UserInfoDto;
import org.study.entity.Order;
import org.study.entity.OrderItem;
import org.study.entity.util.EventType;
import org.study.entity.util.OrderSagaStatus;
import org.study.entity.util.OrderStatus;
import org.study.grpc.client.InventoryGrpcClient;
import org.study.grpc.client.ProductGrpcClient;
import org.study.grpc.client.UserGrpcClient;
import org.study.grpc.product.ProductResponse;
import org.study.kafka.dto.MessageDto;
import org.study.kafka.producer.NotificationProducer;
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

/**
 * Реализация Application Service для управления заказами.
 * Оркестрирует доменную логику, сагу, интеграции с внешними сервисами
 * и отправку уведомлений.
 */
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
    private final NotificationProducer producer;

    /**
     * Создает заказ.
     * Выполняет:
     * - валидацию пользователя,
     * - расчет суммы заказа,
     * - сохранение агрегата,
     * - запуск саги,
     * - публикацию события,
     * - резервирование товаров,
     * - отправку уведомления.
     *
     * @param dto данные запроса
     * @return DTO созданного заказа
     * @throws UserNotFoundException если пользователь не найден
     * @throws OutOfItemException если резервирование товара не удалось
     */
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

        UserInfoDto userInfo = userGrpcClient.getUserInfo(dto.getCustomerId());

        producer.send(
                new MessageDto(
                        userInfo.getEmail(),
                "Order created",
                "Dear %s, your order with id %s was successfully created".formatted(userInfo.getName(), order.getId())
                )
        );

        return dtoRs;
    }

    /**
     * Формирует позицию заказа на основании DTO,
     * запрашивая информацию о товаре через Product Service.
     *
     * @param dtoRq данные позиции заказа
     * @return сущность OrderItem
     */
    private OrderItem toOrderItem(OrderItemDtoRq dtoRq) {
        ProductResponse productInfo = productGrpcClient.getProductInfo(dtoRq.getProductId());

        return new OrderItem(
                dtoRq.getProductId(),
                productInfo.getName(),
                new BigDecimal(productInfo.getPrice()),
                dtoRq.getQuantity()
        );
    }

    /**
     * Возвращает заказ по идентификатору.
     *
     * @param id идентификатор заказа
     * @return DTO заказа
     */
    @Override
    public OrderDtoRs findById(long id) {
        return orderMapper.toDto(orderDomainService.findById(id));
    }

    /**
     * Возвращает список всех заказов.
     *
     * @return список DTO заказов
     */
    @Override
    public List<OrderDtoRs> findAll() {
        return orderDomainService.findAll();
    }

    /**
     * Отменяет заказ:
     * - изменяет статус
     * - фиксирует причину отмены
     * - сохраняет агрегат
     * - создает событие
     * - отправляет уведомление
     * - снимает резерв товаров
     *
     * @param id идентификатор заказа
     */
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

        UserInfoDto userInfo = userGrpcClient.getUserInfo(order.getCustomerId());

        producer.send(
                new MessageDto(
                        userInfo.getEmail(),
                        "Order canceled",
                        "Dear %s! We're sorry, but your order with id %s was canceled".formatted(userInfo.getName(), order.getId())
                )
        );

        inventoryGrpcClient.cancelReservation(id);
    }
}
