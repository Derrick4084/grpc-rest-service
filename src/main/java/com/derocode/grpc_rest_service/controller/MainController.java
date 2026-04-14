package com.derocode.grpc_rest_service.controller;

import com.derocode.customer.AddCustomerRequest;
import com.derocode.customer.CustomerRequest;
import com.derocode.customer.CustomerResponse;
import com.derocode.grpc_rest_service.clients.CustomerGrpcClient;
import com.derocode.grpc_rest_service.clients.OrderGrpcClient;
import com.derocode.grpc_rest_service.clients.ProductGrpcClient;
import com.derocode.grpc_rest_service.clients.ShippingGrpcClient;
import com.derocode.grpc_rest_service.http.*;
import com.derocode.grpc_rest_service.mapper.LombokMapperImpl;
import com.derocode.order.CreateOrderRequest;
import com.derocode.order.CreateOrderResponse;
import com.derocode.order.OrderRequest;
import com.derocode.order.OrderResponse;
import com.derocode.product.AddProductRequest;
import com.derocode.product.ProductRequest;
import com.derocode.product.ProductResponse;
import com.derocode.shipping.CreateShipmentRequest;
import com.derocode.shipping.CreateShipmentResponse;
import com.derocode.shipping.GetShipmentRequest;
import com.derocode.shipping.GetShipmentResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@Slf4j
@RestController
public class MainController {

    private final ProductGrpcClient productGrpcClient;
    private final CustomerGrpcClient customerGrpcClient;
    private final OrderGrpcClient orderGrpcClient;
    private final ShippingGrpcClient shippingGrpcClient;
    private final LombokMapperImpl lombokMapper;

    private Long intToLong(Integer value) {
        return value != null ? value.longValue() : null;
    }

    public MainController(ProductGrpcClient productGrpcClient, CustomerGrpcClient customerGrpcClient, ShippingGrpcClient shippingGrpcClient, OrderGrpcClient orderGrpcClient, LombokMapperImpl lombokMapper) {
        this.productGrpcClient = productGrpcClient;
        this.customerGrpcClient = customerGrpcClient;
        this.shippingGrpcClient = shippingGrpcClient;
        this.orderGrpcClient = orderGrpcClient;
        this.lombokMapper = lombokMapper;
    }

    @PostMapping ("/api/product/find")
    public ResponseEntity<ProductHttpResponse> getProduct(@RequestBody Map<String, Integer>  message) {
        ProductRequest request = ProductRequest.newBuilder()
                .setId(message.get("id"))
                .build();
        ProductResponse response = productGrpcClient.getProductBId(request);
        ProductHttpResponse record = lombokMapper.productResponseToHttp(response);
        return ResponseEntity.ok(record);
    }

    @PostMapping("/api/product/add")
    public ResponseEntity<ProductHttpResponse> addProduct(@RequestBody AddProductHttpRequest message) {
        AddProductRequest request = lombokMapper.productRequestToGrpc(message);
        ProductResponse response = productGrpcClient.addProduct(request);
        ProductHttpResponse httpResponse = lombokMapper.productResponseToHttp(response);
        return ResponseEntity.ok(httpResponse);

    }

    @PostMapping("/api/customer/add")
    public ResponseEntity<CustomerHttpResponse> addCustomer(@RequestBody AddCustomerHttpRequest message) {
        AddCustomerRequest addCustomerRequest = lombokMapper.customerHttpRequestToGrpc(message);

        log.info("This is customer request {}", addCustomerRequest);

        CustomerResponse customerResponse = customerGrpcClient.addCustomer(addCustomerRequest);
        CustomerHttpResponse httpResponse = lombokMapper.customerResponseToHttp(customerResponse);

        log.info("This is CustomerHttpResponse {}", httpResponse);
        return ResponseEntity.ok(httpResponse);
    }

    @PostMapping("/api/customer/find")
    public ResponseEntity<CustomerHttpResponse> getCustomer(@RequestBody Map<String, String> request) {
        CustomerRequest customerRequest = CustomerRequest.newBuilder()
                .setId(request.get("id"))
                .build();
        CustomerResponse customerResponse = customerGrpcClient.getCustomerById(customerRequest);
        CustomerHttpResponse customerHttpResponse = lombokMapper.customerResponseToHttp(customerResponse);
        return ResponseEntity.ok(customerHttpResponse);

    }

    @PostMapping("/api/order/create")
    public ResponseEntity<CreateOrderHttpResponse> createOrder(@RequestBody CreateOrderHttpRequest message) {
        CreateOrderRequest createOrderRequest = lombokMapper.toCreateOrderRequest(message);
        CreateOrderResponse createOrderResponse = orderGrpcClient.createOrder(createOrderRequest);
        CreateOrderHttpResponse httpResponse = lombokMapper.toCreateOrderHttpResponse(createOrderResponse);
        return ResponseEntity.ok(httpResponse);
    }

    @PostMapping("/api/order/find")
    public ResponseEntity<GetOrderHttpResponse> findOrder(@RequestBody GetOrderHttpRequest message) {
        OrderResponse orderResponse = orderGrpcClient.getOrder(
                OrderRequest.newBuilder().setId(message.getId()).build()
        );
        GetOrderHttpResponse httpResponse = lombokMapper.toGetOrderHttpResponse(orderResponse);
        return ResponseEntity.ok(httpResponse);

    }

    @PostMapping("api/shipment/find")
    public ResponseEntity<GetShipmentHttpResponse> findShipment(@RequestBody GetShipmentHttpRequest request) {
        GetShipmentRequest shipmentRequest = GetShipmentRequest.newBuilder()
                .setId(intToLong(request.getId()))
                .build();
        GetShipmentResponse shipmentResponse = shippingGrpcClient.getShipment(shipmentRequest);
        GetShipmentHttpResponse response = lombokMapper.shipmentResponseToHttp(shipmentResponse);
        return ResponseEntity.ok(response);
    }

    @PostMapping("api/shipment/create")
    public ResponseEntity<CreateShipmentHttpResponse> createShipment(@RequestBody CreateShipmentHttpRequest request) {
        CreateShipmentRequest createShipmentRequest = lombokMapper.shipmentCreateHttpRequestToRequest(request);
        CreateShipmentResponse response = shippingGrpcClient.createShipment(createShipmentRequest);
        CreateShipmentHttpResponse httpResponse = lombokMapper.shipmentCreateResponseToHttp(response);
        return ResponseEntity.ok(httpResponse);
    }

}
