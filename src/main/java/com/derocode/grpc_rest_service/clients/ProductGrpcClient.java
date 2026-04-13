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

import java.util.List;
import java.util.Map;

@Slf4j
@Component
public class ProductGrpcClient {

    private final ProductServiceGrpc.ProductServiceBlockingStub stub;

    public ProductGrpcClient(@Value("${grpc.client.product.address}") String host) {

//        GrpcTracing grpcTracing = GrpcTracing.create(
//                Tracing.newBuilder()
//                        .localIp("127.0.0.1")
//                        .localPort(9144)
//                        .localServiceName("ProductService")
//                        .build()
//        );

        ManagedChannel managedChannel = ManagedChannelBuilder
                .forTarget(host)
                .defaultServiceConfig(Map.of(
                        "methodConfig", List.of(Map.of(
                                "name", List.of(Map.of("service","com.derocode.product.ProductService")),
                                "retryPolicy", Map.of(
                                        "maxAttempts", 5,
                                        "initialBackoff", "0.5s",
                                        "maxBackoff", "5s",
                                        "backoffMultiplier", 2,
                                        "retryableStatusCodes", List.of("UNAVAILABLE", "DEADLINE_EXCEEDED")
                                )
                        ))
                ))
                .enableRetry()
                .usePlaintext()
                .build();

        this.stub = ProductServiceGrpc.newBlockingStub(managedChannel);
    }

    public ProductResponse getProductBId(ProductRequest request) {
        return stub.getProductById(request);
    }

    public ProductResponse addProduct(AddProductRequest request) {
        return stub.addProduct(request);
    }

}
