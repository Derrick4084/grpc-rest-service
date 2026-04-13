package com.derocode.grpc_rest_service.clients;


import com.derocode.customer.AddCustomerRequest;
import com.derocode.customer.CustomerRequest;
import com.derocode.customer.CustomerResponse;
import com.derocode.customer.CustomerServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class CustomerGrpcClient {

    private final CustomerServiceGrpc.CustomerServiceBlockingStub stub;

    public CustomerGrpcClient(@Value("${grpc.client.customer.address}") String host) {

//        GrpcTracing grpcTracing = GrpcTracing.create(
//                Tracing.newBuilder()
//                        .localIp("127.0.0.1")
//                        .localPort(9144)
//                        .localServiceName("CustomerService")
//                        .build()
//        );

        ManagedChannel managedChannel = ManagedChannelBuilder
                .forTarget(host)
                .defaultServiceConfig(Map.of(
                        "methodConfig", List.of(Map.of(
                                "name", List.of(Map.of("service","com.derocode.customer.CustomerService")),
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

        this.stub = CustomerServiceGrpc.newBlockingStub(managedChannel);
    }

    public CustomerResponse getCustomerById(CustomerRequest request) {
        return stub.getCustomerById(request);
    }

    public CustomerResponse addCustomer(AddCustomerRequest request) {
        return stub.addCustomer(request);
    }
}
