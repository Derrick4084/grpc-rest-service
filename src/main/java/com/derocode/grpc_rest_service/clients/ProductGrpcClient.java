package com.derocode.grpc_rest_service.clients;


import com.derocode.grpc_rest_service.handlers.GrpcStatusException;
import com.derocode.product.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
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
                                "name", List.of(Map.of("service","product.ProductService")),
                                "retryPolicy", Map.of(
                                        "maxAttempts", 5.0,
                                        "initialBackoff", "0.5s",
                                        "maxBackoff", "5s",
                                        "backoffMultiplier", 2.0,
                                        "retryableStatusCodes", List.of("UNAVAILABLE", "DEADLINE_EXCEEDED")
                                )
                        ))
                ))
                .enableRetry()
                .usePlaintext()
                .build();

        this.stub = ProductServiceGrpc.newBlockingStub(managedChannel);
    }

    public ProductResponse getProductBId(ProductRequest request) throws GrpcStatusException {
        try {
            return stub.getProductById(request);
        } catch (StatusRuntimeException e) {
            throw new GrpcStatusException(e);
        }

    }

    public ProductResponse getProductByName(ProductRequestByName request) throws GrpcStatusException {
        try {
            return stub.getProductByName(request);
        } catch (StatusRuntimeException e) {
            throw new GrpcStatusException(e);
        }

    }

    public ProductResponse addProduct(AddProductRequest request) throws GrpcStatusException {
        try {
            return stub.addProduct(request);
        } catch (StatusRuntimeException e) {
            throw new GrpcStatusException(e);
        }

    }


}
