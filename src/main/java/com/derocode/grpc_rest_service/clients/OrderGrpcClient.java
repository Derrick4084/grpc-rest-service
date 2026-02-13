package com.derocode.grpc_rest_service.clients;



import com.derocode.order.OrderRequest;
import com.derocode.order.OrderResponse;
import com.derocode.order.OrderServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
@Slf4j
public class OrderGrpcClient {

    private final OrderServiceGrpc.OrderServiceBlockingStub stub;

    public OrderGrpcClient(@Value("${grpc.port}") int port,
                           @Value("${grpc.order.host}") String host) {

        ManagedChannel channel = ManagedChannelBuilder
                .forAddress(host, port)
                .usePlaintext()
                .build();

        this.stub = OrderServiceGrpc.newBlockingStub(channel);

    }

    public OrderResponse createOrder(OrderRequest request) {
        return stub.createOrder(request);
    }

}
