package org.study.grpc.server;

import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;
import org.study.entity.Product;
import org.study.grpc.product.ProductRequest;
import org.study.grpc.product.ProductResponse;
import org.study.grpc.product.ProductServiceGrpc;
import org.study.service.ProductService;

/**
 * gRPC-сервис для интеграции с другими микросервисами.
 * Предоставляет получение информации о продукте по id.
 */
@GrpcService
@RequiredArgsConstructor
public class ProductGrpcService extends ProductServiceGrpc.ProductServiceImplBase{

    private final ProductService productService;

    /**
     * Возвращает базовую информацию о продукте.
     *
     * @param request gRPC-запрос
     * @param responseObserver observer для ответа
     */
    public void getProductById(ProductRequest request,
                               StreamObserver<ProductResponse> responseObserver) {
        Product product = productService.findById(request.getId());

        ProductResponse response = ProductResponse.newBuilder()
                .setName(product.getName())
                .setPrice(product.getUnitPrice().toString())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
