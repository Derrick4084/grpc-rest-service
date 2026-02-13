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

@Component
@Slf4j
public class CustomerGrpcClient {

    private final CustomerServiceGrpc.CustomerServiceBlockingStub stub;

    public CustomerGrpcClient(@Value("${grpc.port}") int port,
                              @Value("${grpc.customer.host}") String host) {

        ManagedChannel managedChannel = ManagedChannelBuilder
                .forAddress(host,port)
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
