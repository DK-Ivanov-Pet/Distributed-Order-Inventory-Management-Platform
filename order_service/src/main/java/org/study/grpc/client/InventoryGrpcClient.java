package org.study.grpc.client;

import com.google.protobuf.Empty;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;
import org.study.grpc.inventory.CancelAllReservationRequest;
import org.study.grpc.inventory.InventoryServiceGrpc;
import org.study.grpc.inventory.ReserveItemRequest;
import org.study.grpc.inventory.ReserveItemResponse;

@Service
public class InventoryGrpcClient {

    @GrpcClient("inventory-service")
    private InventoryServiceGrpc.InventoryServiceBlockingStub stub;

    public boolean reserveItem(long productId, long orderId, long count) {
        ReserveItemRequest request = ReserveItemRequest.newBuilder()
                .setCount(count)
                .setOrderId(orderId)
                .setProductId(productId)
                .build();

        ReserveItemResponse response = stub.reserveItem(request);

        return response.getSuccess();
    }

    public void cancelReservation(long orderId) {

        CancelAllReservationRequest request = CancelAllReservationRequest.newBuilder()
                .setOrderId(orderId)
                .build();

        stub.cancelAllReservation(request);
    }
}
