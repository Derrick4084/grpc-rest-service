package com.derocode.grpc_rest_service.clients;


import com.derocode.customer.AddCustomerRequest;
import com.derocode.customer.CustomerRequest;
import com.derocode.customer.CustomerResponse;
import com.derocode.customer.CustomerServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class CustomerGrpcClient {

    private final CustomerServiceGrpc.CustomerServiceBlockingStub stub;
    private static final String serverAddress = System.getenv("CUSTOMER_SERVICE_ADDR");
    private static final Integer port = Integer.parseInt(System.getenv("GRPC-PORT"));

    public CustomerGrpcClient() {
        this(ManagedChannelBuilder.forAddress(serverAddress, port).usePlaintext());
    }

    public CustomerGrpcClient(ManagedChannelBuilder<?> usePlaintText) {
        ManagedChannel managedChannel = usePlaintText.build();
        stub = CustomerServiceGrpc.newBlockingStub(managedChannel);
    }

    public CustomerResponse getCustomerById(CustomerRequest request) {
        return stub.getCustomerById(request);
    }

    public CustomerResponse addCustomer(AddCustomerRequest request) {
        return stub.addCustomer(request);
    }
}
