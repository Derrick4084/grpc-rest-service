package com.derocode.grpc_rest_service.clients;



import com.derocode.grpc_rest_service.http.CreateOrderHttpRequest;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import com.derocode.order.OrderServiceGrpc;
import com.derocode.order.CreateOrderResponse;
import com.derocode.order.CreateOrderRequest;
import com.derocode.order.OrderResponse;
import com.derocode.order.OrderRequest;

import java.util.List;
import java.util.Map;


@Component
@Slf4j
public class OrderGrpcClient {




    private final OrderServiceGrpc.OrderServiceBlockingStub stub;

    public OrderGrpcClient(@Value("${grpc.client.order.address}") String host) {
//        GrpcTracing grpcTracing = GrpcTracing.create(
//                Tracing.newBuilder()
//                        .localIp("127.0.0.1")
//                        .localPort(9144)
//                        .localServiceName("OrderService")
//                        .build()
//        );

        ManagedChannel managedChannel = ManagedChannelBuilder
                .forTarget(host)
                .defaultServiceConfig(Map.of(
                        "methodConfig", List.of(Map.of(
                                "name", List.of(Map.of("service","com.derocode.order.OrderService")),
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

        this.stub = OrderServiceGrpc.newBlockingStub(managedChannel);

    }

    public CreateOrderResponse createOrder(CreateOrderRequest request) {
        return stub.createOrder(request);
    }

    public OrderResponse getOrder(OrderRequest request) {
        return stub.getOrder(request);
    }

}
