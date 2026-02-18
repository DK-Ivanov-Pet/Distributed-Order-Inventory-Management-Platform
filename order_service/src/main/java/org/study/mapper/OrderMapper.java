package org.study.mapper;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.study.dto.OrderDtoRq;
import org.study.dto.OrderDtoRs;
import org.study.dto.OrderItemDtoRs;
import org.study.entity.Order;
import org.study.entity.OrderItem;

/**
 * Маппер для преобразования между сущностями заказа и DTO.
 */
@Mapper(componentModel = "spring")
public interface OrderMapper {

    /**
     * Преобразует DTO создания заказа в сущность Order.
     *
     * @param dto данные запроса
     * @return сущность Order
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", expression = "java(OrderStatus.CREATED)")
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "items", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "cancelledAt", ignore = true)
    @Mapping(target = "cancellationReason", ignore = true)
    Order toEntity(OrderDtoRq dto);

    /**
     * Преобразует сущность Order в DTO ответа.
     *
     * @param entity сущность заказа
     * @return DTO заказа
     */
    @Mapping(source = "customerId", target = "customerId")
    @Mapping(source = "totalAmount", target = "totalAmount")
    @Mapping(source = "currency", target = "currency")
    @Mapping(source = "items", target = "items")
    @Mapping(target = "address", ignore = true)
    OrderDtoRs toDto(Order entity);

    /**
     * Преобразует сущность OrderItem в DTO.
     *
     * @param entity сущность позиции заказа
     * @return DTO позиции
     */
    @Mapping(source = "productName", target = "productName")
    @Mapping(source = "unitPrice", target = "unitPrice")
    @Mapping(source = "quantity", target = "quantity")
    OrderItemDtoRs toDto(OrderItem entity);

    /**
     * Связывает позиции заказа с родительским заказом после маппинга.
     *
     * @param order заказ
     */
    @AfterMapping
    default void linkItems(@MappingTarget Order order) {
        if (order.getItems() != null) {
            for (OrderItem item : order.getItems()) {
                item.setOrder(order);
            }
        }
    }
}
