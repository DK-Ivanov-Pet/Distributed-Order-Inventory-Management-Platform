package org.study.grpc.server;

import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;
import org.study.entity.Product;
import org.study.grpc.product.ProductRequest;
import org.study.grpc.product.ProductResponse;
import org.study.grpc.product.ProductServiceGrpc;
import org.study.service.ProductService;

@GrpcService
@RequiredArgsConstructor
public class ProductGrpcService extends ProductServiceGrpc.ProductServiceImplBase{

    private final ProductService productService;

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
