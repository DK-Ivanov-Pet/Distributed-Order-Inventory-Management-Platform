package org.study.mapper;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.study.dto.OrderDtoRq;
import org.study.dto.OrderDtoRs;
import org.study.dto.OrderItemDtoRq;
import org.study.dto.OrderItemDtoRs;
import org.study.entity.Order;
import org.study.entity.OrderItem;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", expression = "java(OrderStatus.CREATED)")
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "items", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "cancelledAt", ignore = true)
    @Mapping(target = "cancellationReason", ignore = true)
    Order toEntity(OrderDtoRq dto);

//    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "order", ignore = true)
////    @Mapping(target = "totalPrice", expression = "java(dto.getUnitPrice().multiply(java.math.BigDecimal.valueOf(dto.getQuantity())))")
//    OrderItem toEntity(OrderItemDtoRq dto);

    @Mapping(source = "customerId", target = "customerId")
    @Mapping(source = "totalAmount", target = "totalAmount")
    @Mapping(source = "currency", target = "currency")
    @Mapping(source = "items", target = "items")
    @Mapping(target = "address", ignore = true)
    OrderDtoRs toDto(Order entity);

    @Mapping(source = "productName", target = "productName")
    @Mapping(source = "unitPrice", target = "unitPrice")
    @Mapping(source = "quantity", target = "quantity")
    OrderItemDtoRs toDto(OrderItem entity);

    // -------- Post-processing --------

    @AfterMapping
    default void linkItems(@MappingTarget Order order) {
        if (order.getItems() != null) {
            for (OrderItem item : order.getItems()) {
                item.setOrder(order);
            }
        }
    }
}
