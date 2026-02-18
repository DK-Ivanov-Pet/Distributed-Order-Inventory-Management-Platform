package org.study.grpc.client;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;
import org.study.grpc.inventory.CancelAllReservationRequest;
import org.study.grpc.inventory.InventoryServiceGrpc;
import org.study.grpc.inventory.ReserveItemRequest;
import org.study.grpc.inventory.ReserveItemResponse;

/**
 * gRPC-клиент для взаимодействия с Inventory Service.
 * Используется для резервирования и отмены резервов товаров.
 */
@Service
public class InventoryGrpcClient {

    @GrpcClient("inventory-service")
    private InventoryServiceGrpc.InventoryServiceBlockingStub stub;

    /**
     * Резервирует товар в Inventory Service.
     *
     * @param productId идентификатор товара
     * @param orderId идентификатор заказа
     * @param count количество для резервирования
     * @return true если резерв успешен, иначе false
     */
    public boolean reserveItem(long productId, long orderId, long count) {
        ReserveItemRequest request = ReserveItemRequest.newBuilder()
                .setCount(count)
                .setOrderId(orderId)
                .setProductId(productId)
                .build();

        ReserveItemResponse response = stub.reserveItem(request);

        return response.getSuccess();
    }

    /**
     * Отменяет все резервы по заказу в Inventory Service.
     *
     * @param orderId идентификатор заказа
     */
    public void cancelReservation(long orderId) {

        CancelAllReservationRequest request = CancelAllReservationRequest.newBuilder()
                .setOrderId(orderId)
                .build();

        stub.cancelAllReservation(request);
    }
}
