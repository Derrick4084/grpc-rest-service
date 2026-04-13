package com.derocode.grpc_rest_service.clients;



import com.derocode.shipping.ShippingServiceGrpc;
import com.derocode.shipping.GetShipmentRequest;
import com.derocode.shipping.GetShipmentResponse;
import com.derocode.shipping.CreateShipmentResponse;
import com.derocode.shipping.CreateShipmentRequest;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class ShippingGrpcClient {

    private final ShippingServiceGrpc.ShippingServiceBlockingStub stub;

    public ShippingGrpcClient(@Value("${grpc.client.shipping.address}") String host) {
//        GrpcTracing grpcTracing = GrpcTracing.create(
//                Tracing.newBuilder()
//                        .localIp("127.0.0.1")
//                        .localPort(9144)
//                        .localServiceName("ShippingService")
//                        .build()
//        );

        ManagedChannel managedChannel = ManagedChannelBuilder
                .forTarget(host)
                .defaultServiceConfig(Map.of(
                        "methodConfig", List.of(Map.of(
                                "name", List.of(Map.of("service","com.derocode.shipping.ShippingService")),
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

        this.stub = ShippingServiceGrpc.newBlockingStub(managedChannel);
    }

    public GetShipmentResponse getShipment(GetShipmentRequest request) {
        return stub.getShipment(request);
    }

    public CreateShipmentResponse createShipment(CreateShipmentRequest request) {
        return stub.createShipment(request);
    }

}
