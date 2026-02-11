package org.study.grpc.client;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;
import org.study.grpc.product.ProductRequest;
import org.study.grpc.product.ProductResponse;
import org.study.grpc.product.ProductServiceGrpc;

@Service
public class ProductGrpcClient {

    @GrpcClient("product-service")
    private ProductServiceGrpc.ProductServiceBlockingStub stub;

    public ProductResponse getProductInfo(long productId) {
        ProductRequest request = ProductRequest.newBuilder()
                .setId(productId)
                .build();

        return stub.getProductById(request);
    }
}
