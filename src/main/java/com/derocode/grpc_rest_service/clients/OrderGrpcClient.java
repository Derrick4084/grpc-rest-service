package com.derocode.grpc_rest_service.clients;


import com.derocode.order.OrderRequest;
import com.derocode.order.OrderResponse;
import com.derocode.order.OrderServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderGrpcClient {
    private final OrderServiceGrpc.OrderServiceBlockingStub stub;


    public OrderGrpcClient() {
        this(ManagedChannelBuilder.forAddress("localhost", 8052)
                .usePlaintext());
    }

    public OrderGrpcClient(ManagedChannelBuilder<?> usePlainText) {
        ManagedChannel managedChannel = usePlainText.build();
        stub = OrderServiceGrpc.newBlockingStub(managedChannel);
    }

    public OrderResponse createOrder(OrderRequest request) {
        return stub.createOrder(request);
    }
}
