package com.derocode.grpc_rest_service.clients;


import com.derocode.product.AddProductRequest;
import com.derocode.product.ProductRequest;
import com.derocode.product.ProductResponse;
import com.derocode.product.ProductServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ProductGrpcClient {

    private final ProductServiceGrpc.ProductServiceBlockingStub stub;

    public ProductGrpcClient(@Value("${grpc.port}") int port,
                             @Value("${grpc.product.host}") String host) {

        ManagedChannel channel = ManagedChannelBuilder
                .forAddress(host, port)
                .usePlaintext()
                .build();

        this.stub = ProductServiceGrpc.newBlockingStub(channel);
    }

    public ProductResponse getProductBId(ProductRequest request) {
        return stub.getProductById(request);
    }

    public ProductResponse addProduct(AddProductRequest request) {
        return stub.addProduct(request);
    }

}
