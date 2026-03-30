package com.derocode.grpc_rest_service.clients;



import com.derocode.grpc_rest_service.http.CreateOrderHttpRequest;
import com.derocode.order.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
@Slf4j
public class OrderGrpcClient {

    private final OrderServiceGrpc.OrderServiceBlockingStub stub;

    public OrderGrpcClient(@Value("${grpc.client.order.address}") String host) {

        ManagedChannel channel = ManagedChannelBuilder
                .forTarget(host)
                .usePlaintext()
                .build();

        this.stub = OrderServiceGrpc.newBlockingStub(channel);

    }

    public CreateOrderResponse createOrder(CreateOrderRequest request) {
        return stub.createOrder(request);
    }

    public OrderResponse getOrder(OrderRequest request) {
        return stub.getOrder(request);
    }

}
