package org.study.grpc.client;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;
import org.study.grpc.product.ProductRequest;
import org.study.grpc.product.ProductResponse;
import org.study.grpc.product.ProductServiceGrpc;

/**
 * gRPC-клиент для взаимодействия с Product Service.
 * Используется для получения информации о товаре.
 */
@Service
public class ProductGrpcClient {

    @GrpcClient("product-service")
    private ProductServiceGrpc.ProductServiceBlockingStub stub;

    /**
     * Получает информацию о товаре по идентификатору.
     *
     * @param productId идентификатор товара
     * @return ответ сервиса с данными о товаре
     */
    public ProductResponse getProductInfo(long productId) {
        ProductRequest request = ProductRequest.newBuilder()
                .setId(productId)
                .build();

        return stub.getProductById(request);
    }
}
