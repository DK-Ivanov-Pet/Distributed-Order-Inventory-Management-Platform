package org.study.grpc.server;

import com.google.protobuf.Empty;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;
import org.study.grpc.inventory.CancelAllReservationRequest;
import org.study.grpc.inventory.InventoryServiceGrpc;
import org.study.grpc.inventory.ReserveItemRequest;
import org.study.grpc.inventory.ReserveItemResponse;
import org.study.service.StockReservationService;

/**
 * gRPC-сервис для управления резервированием товаров.
 * Обеспечивает взаимодействие с внешними сервисами по протоколу gRPC.
 */
@GrpcService
@RequiredArgsConstructor
public class InventoryGrpcService extends InventoryServiceGrpc.InventoryServiceImplBase {

    private final StockReservationService service;

    /**
     * Резервирует товар по заказу.
     *
     * @param request запрос с данными заказа и количеством товара
     * @param responseObserver наблюдатель для отправки ответа клиенту
     */
    public void reserveItem(ReserveItemRequest request,
                            StreamObserver<ReserveItemResponse> responseObserver) {
        boolean success = service.reserveItem(request.getOrderId(), request.getProductId(), request.getCount());
        ReserveItemResponse response = ReserveItemResponse.newBuilder()
                .setSuccess(success)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    /**
     * Отменяет все резервы по указанному заказу.
     *
     * @param request запрос с идентификатором заказа
     * @param responseObserver наблюдатель для завершения вызова
     */
    public void cancelAllReservation(CancelAllReservationRequest request,
                                     StreamObserver<Empty> responseObserver) {
        service.cancelAllReservationByOrderId(request.getOrderId());
        responseObserver.onCompleted();
    }
}
