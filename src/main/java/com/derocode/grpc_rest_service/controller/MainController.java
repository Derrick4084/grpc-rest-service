package com.derocode.grpc_rest_service.controller;

import com.derocode.customer.AddCustomerRequest;
import com.derocode.customer.CustomerRequest;
import com.derocode.customer.CustomerResponse;
import com.derocode.grpc_rest_service.clients.CustomerGrpcClient;
import com.derocode.grpc_rest_service.clients.OrderGrpcClient;
import com.derocode.grpc_rest_service.clients.ProductGrpcClient;
import com.derocode.grpc_rest_service.clients.ShippingGrpcClient;
import com.derocode.grpc_rest_service.http.customer.AddCustomerHttpRequest;
import com.derocode.grpc_rest_service.http.customer.GetCustomerHttpRequest;
import com.derocode.grpc_rest_service.http.customer.CustomerHttpResponse;
import com.derocode.grpc_rest_service.http.order.CreateOrderHttpRequest;
import com.derocode.grpc_rest_service.http.order.GetOrderHttpRequest;
import com.derocode.grpc_rest_service.http.order.OrderHttpResponse;
import com.derocode.grpc_rest_service.http.product.AddProductHttpRequest;
import com.derocode.grpc_rest_service.http.product.GetProductHttpRequest;
import com.derocode.grpc_rest_service.http.product.ProductHttpResponse;
import com.derocode.grpc_rest_service.http.shipping.CreateShipmentHttpRequest;
import com.derocode.grpc_rest_service.http.shipping.GetShipmentHttpRequest;
import com.derocode.grpc_rest_service.http.shipping.ShipmentHttpResponse;
import com.derocode.grpc_rest_service.mapper.*;
import com.derocode.order.CreateOrderRequest;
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

@Slf4j
@RestController
public class MainController {

    private final ProductGrpcClient productGrpcClient;
    private final CustomerGrpcClient customerGrpcClient;
    private final OrderGrpcClient orderGrpcClient;
    private final ShippingGrpcClient shippingGrpcClient;


    private final ProductMapperImpl productMapper;
    private final CustomerMapperImpl customerMapper;
    private final OrderMapperImpl orderMapper;
    private final ShipmentMapperImpl shipmentMapper;

    private Long intToLong(Integer value) {
        return value != null ? value.longValue() : null;
    }

    public MainController(ProductGrpcClient productGrpcClient, CustomerGrpcClient customerGrpcClient, ShippingGrpcClient shippingGrpcClient, OrderGrpcClient orderGrpcClient, ProductMapperImpl productMapper, CustomerMapperImpl customerMapper, OrderMapperImpl orderMapper, ShipmentMapperImpl shipmentMapper) {
        this.productGrpcClient = productGrpcClient;
        this.customerGrpcClient = customerGrpcClient;
        this.shippingGrpcClient = shippingGrpcClient;
        this.orderGrpcClient = orderGrpcClient;
        this.productMapper = productMapper;
        this.customerMapper = customerMapper;
        this.orderMapper = orderMapper;
        this.shipmentMapper = shipmentMapper;
    }

    @PostMapping ("/api/product/find")
    public ResponseEntity<ProductHttpResponse> getProduct(@RequestBody GetProductHttpRequest request) {
        ProductRequest productRequest = ProductRequest.newBuilder()
                .setId(request.getId())
                .build();
        ProductResponse response = productGrpcClient.getProductBId(productRequest);
        ProductHttpResponse productHttpResponse = productMapper.protoToHttpGet(response);
        return ResponseEntity.ok(productHttpResponse);
    }

    @PostMapping("/api/product/add")
    public ResponseEntity<ProductHttpResponse> addProduct(@RequestBody AddProductHttpRequest request) {
        AddProductRequest addProductRequest = productMapper.httpToProtoAdd(request);
        ProductResponse productResponse = productGrpcClient.addProduct(addProductRequest);
        ProductHttpResponse httpResponse = productMapper.protoToHttpAdd(productResponse);
        return ResponseEntity.ok(httpResponse);

    }


    @PostMapping("/api/customer/add")
    public ResponseEntity<CustomerHttpResponse> addCustomer(@RequestBody AddCustomerHttpRequest request) {

        AddCustomerRequest addCustomerRequest = customerMapper.httpToProtoAdd(request);
        log.info("This is customer request {}", addCustomerRequest);

        CustomerResponse customerResponse = customerGrpcClient.addCustomer(addCustomerRequest);
        CustomerHttpResponse httpResponse = customerMapper.protoToHttpAdd(customerResponse);

        log.info("This is CustomerHttpResponse {}", httpResponse);
        return ResponseEntity.ok(httpResponse);
    }

    @PostMapping("/api/customer/find")
    public ResponseEntity<CustomerHttpResponse> getCustomer(@RequestBody GetCustomerHttpRequest request) {
        CustomerRequest customerRequest = customerMapper.httpToProtoGet(request);
        CustomerResponse customerResponse = customerGrpcClient.getCustomerById(customerRequest);
        CustomerHttpResponse customerHttpResponse = customerMapper.protoToHttpAdd(customerResponse);
        return ResponseEntity.ok(customerHttpResponse);
    }

    @PostMapping("/api/order/create")
    public ResponseEntity<OrderHttpResponse> createOrder(@RequestBody CreateOrderHttpRequest request) {
        CreateOrderRequest createOrderRequest = orderMapper.httpToProtoCreate(request);
        OrderResponse orderResponse = orderGrpcClient.createOrder(createOrderRequest);
        OrderHttpResponse httpResponse = orderMapper.protoToHttpCreate(orderResponse);
        return ResponseEntity.ok(httpResponse);
    }

    @PostMapping("/api/order/find")
    public ResponseEntity<OrderHttpResponse> findOrder(@RequestBody GetOrderHttpRequest request) {
        OrderResponse orderResponse = orderGrpcClient.getOrder(
                OrderRequest.newBuilder().setId(request.getId()).build()
        );
        OrderHttpResponse httpResponse = orderMapper.protoToHttpGet(orderResponse);
        return ResponseEntity.ok(httpResponse);

    }

    @PostMapping("api/shipment/find")
    public ResponseEntity<ShipmentHttpResponse> findShipment(@RequestBody GetShipmentHttpRequest request) {
        GetShipmentRequest shipmentRequest = GetShipmentRequest.newBuilder()
                .setId(intToLong(request.getId()))
                .build();
        GetShipmentResponse shipmentResponse = shippingGrpcClient.getShipment(shipmentRequest);
        ShipmentHttpResponse response = shipmentMapper.protoToHttpGet(shipmentResponse);
        return ResponseEntity.ok(response);
    }

    @PostMapping("api/shipment/create")
    public ResponseEntity<ShipmentHttpResponse> createShipment(@RequestBody CreateShipmentHttpRequest request) {
        CreateShipmentRequest createShipmentRequest = shipmentMapper.httpToProtoCreate(request);
        CreateShipmentResponse response = shippingGrpcClient.createShipment(createShipmentRequest);
        ShipmentHttpResponse httpResponse = shipmentMapper.protoToHttpCreate(response);
        return ResponseEntity.ok(httpResponse);
    }

}
