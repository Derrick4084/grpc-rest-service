package com.derocode.grpc_rest_service.clients;


import com.derocode.customer.*;
import com.derocode.grpc_rest_service.handlers.GrpcStatusException;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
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
                                "name", List.of(Map.of("service","customer.CustomerService")),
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

        this.stub = CustomerServiceGrpc.newBlockingStub(managedChannel);
    }

    public CustomerResponse getCustomerById(CustomerRequestById request) throws GrpcStatusException{
        try {
            return stub.getCustomerById(request);
        } catch (StatusRuntimeException e) {
            throw new GrpcStatusException(e);
        }
    }

    public CustomerResponse getCustomerByEmail(CustomerRequestByEmail request) throws GrpcStatusException {
        try {
            return stub.getCustomerByEmail(request);
        } catch (StatusRuntimeException e) {
            throw new GrpcStatusException(e);
        }
    }

    public CustomerResponse addCustomer(AddCustomerRequest request) throws GrpcStatusException{
        try {
            return stub.addCustomer(request);
        } catch (StatusRuntimeException e) {
            throw new GrpcStatusException(e);
        }

    }

    public CustomerResponseList getAll(Empty empty) {
        return stub.getAllCustomers(empty);
    }
}
