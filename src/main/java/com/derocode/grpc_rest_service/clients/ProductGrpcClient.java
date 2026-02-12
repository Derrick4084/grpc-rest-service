package com.derocode.grpc_rest_service.clients;


import com.derocode.product.AddProductRequest;
import com.derocode.product.ProductRequest;
import com.derocode.product.ProductResponse;
import com.derocode.product.ProductServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProductGrpcClient {

    private final ProductServiceGrpc.ProductServiceBlockingStub stub;
    private static final String serverAddress = System.getenv("PRODUCT_SERVICE_ADDR");
    private static final Integer port = Integer.parseInt(System.getenv("GRPC-PORT"));

    public ProductGrpcClient() {
        this(ManagedChannelBuilder.forAddress(serverAddress, port)
                .usePlaintext());
    }

    public ProductGrpcClient(ManagedChannelBuilder<?> usePlainText) {
        ManagedChannel managedChannel = usePlainText.build();
        stub = ProductServiceGrpc.newBlockingStub(managedChannel);
    }

    public ProductResponse getProductBId(ProductRequest request) {
        return stub.getProductById(request);
    }

    public ProductResponse addProduct(AddProductRequest request) {
        return stub.addProduct(request);
    }
}
