package com.derocode.grpc_rest_service.controller;

import com.derocode.customer.*;
//import com.derocode.customer.CustomerRequest;
import com.derocode.grpc_rest_service.clients.CustomerGrpcClient;
import com.derocode.grpc_rest_service.clients.OrderGrpcClient;
import com.derocode.grpc_rest_service.clients.ProductGrpcClient;
import com.derocode.grpc_rest_service.clients.ShippingGrpcClient;
import com.derocode.grpc_rest_service.handlers.GrpcStatusException;
import com.derocode.grpc_rest_service.http.customer.AddCustomerHttpRequest;
//import com.derocode.grpc_rest_service.http.customer.GetCustomerHttpRequest;
import com.derocode.grpc_rest_service.http.customer.CustomerHttpRequestByEmail;
import com.derocode.grpc_rest_service.http.customer.CustomerHttpRequestById;
import com.derocode.grpc_rest_service.http.customer.CustomerHttpResponse;
import com.derocode.grpc_rest_service.http.order.CreateOrderHttpRequest;
import com.derocode.grpc_rest_service.http.order.GetOrderHttpRequest;
import com.derocode.grpc_rest_service.http.order.OrderHttpResponse;
import com.derocode.grpc_rest_service.http.product.AddProductHttpRequest;
import com.derocode.grpc_rest_service.http.product.GetProductHttpRequest;
import com.derocode.grpc_rest_service.http.product.ProductByNameHttpRequest;
import com.derocode.grpc_rest_service.http.product.ProductHttpResponse;
import com.derocode.grpc_rest_service.http.shipping.CreateShipmentHttpRequest;
import com.derocode.grpc_rest_service.http.shipping.GetShipmentHttpRequest;
import com.derocode.grpc_rest_service.http.shipping.ShipmentHttpResponse;
import com.derocode.grpc_rest_service.http.user.UserLoginRequest;
import com.derocode.grpc_rest_service.mapper.*;
import com.derocode.grpc_rest_service.services.JwtService;
import com.derocode.order.CreateOrderRequest;
import com.derocode.order.OrderRequest;
import com.derocode.order.OrderResponse;
import com.derocode.product.AddProductRequest;
import com.derocode.product.ProductRequest;
import com.derocode.product.ProductRequestByName;
import com.derocode.product.ProductResponse;
import com.derocode.shipping.CreateShipmentRequest;
import com.derocode.shipping.CreateShipmentResponse;
import com.derocode.shipping.GetShipmentRequest;
import com.derocode.shipping.GetShipmentResponse;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
public class MainController {

    private final ProductGrpcClient productGrpcClient;
    private final CustomerGrpcClient customerGrpcClient;
    private final OrderGrpcClient orderGrpcClient;
    private final ShippingGrpcClient shippingGrpcClient;
    private final ProductMapperImpl productMapper;
    private final CustomerMapperImpl customerMapper;
    private final OrderMapperImpl orderMapper;
    private final ShipmentMapperImpl shipmentMapper;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;


    private Long intToLong(Integer value) {
        return value != null ? value.longValue() : null;
    }

    // ** Product Domain ** //
    @PostMapping ("/api/product/findById")
    public ResponseEntity<ProductHttpResponse> getProduct(@RequestBody @NonNull ProductRequest message) throws GrpcStatusException {
        ProductRequest request = ProductRequest.newBuilder()
                .setId(message.getId())
                .build();
        ProductResponse response = productGrpcClient.getProductBId(request);
        ProductHttpResponse record = productMapper.protoToHttpGet(response);
        return ResponseEntity.status(HttpStatus.FOUND).body(record);
    }

    @PostMapping ("/api/product/findByName")
    public ResponseEntity<ProductHttpResponse> getProductByName(@RequestBody @NonNull ProductByNameHttpRequest request) throws GrpcStatusException {
        ProductRequestByName message = ProductRequestByName.newBuilder()
                .setProductName(request.getProductName())
                .build();
        ProductResponse response = productGrpcClient.getProductByName(message);
        ProductHttpResponse record = productMapper.protoToHttpGet(response);
        return ResponseEntity.status(HttpStatus.FOUND).body(record);
    }

    @PostMapping("/api/product/add")
    public ResponseEntity<ProductHttpResponse> addProduct(@RequestBody AddProductHttpRequest message) throws GrpcStatusException {
        AddProductRequest request = productMapper.httpToProtoAdd(message);
        ProductResponse response = productGrpcClient.addProduct(request);
        ProductHttpResponse httpResponse = productMapper.protoToHttpAdd(response);
        return ResponseEntity.status(HttpStatus.CREATED).body(httpResponse);
    }



    // ** Customer Domain ** //
    @PostMapping("/api/customer/findById")
    public ResponseEntity<CustomerHttpResponse> findById(@RequestBody @NonNull CustomerHttpRequestById request) throws GrpcStatusException {
        CustomerRequestById customerRequest = CustomerRequestById.newBuilder()
                .setId(request.getId()).build();
        CustomerResponse customerResponse = customerGrpcClient.getCustomerById(customerRequest);
        CustomerHttpResponse customerHttpResponse = customerMapper.customerResponseGrpcToHttp(customerResponse);
        return ResponseEntity.status(HttpStatus.FOUND).body(customerHttpResponse);
    }

    @PostMapping("/api/customer/findByEmail")
    public ResponseEntity<CustomerHttpResponse> findByEmail(@RequestBody @NonNull CustomerHttpRequestByEmail request) throws GrpcStatusException {
        CustomerRequestByEmail customerRequest = CustomerRequestByEmail.newBuilder()
                .setEmail(request.getEmail()).build();
        CustomerResponse customerResponse = customerGrpcClient.getCustomerByEmail(customerRequest);
        CustomerHttpResponse customerHttpResponse = customerMapper.customerResponseGrpcToHttp(customerResponse);
        return ResponseEntity.status(HttpStatus.FOUND).body(customerHttpResponse);
    }

    @PostMapping("/api/customer/add")
    public ResponseEntity<CustomerHttpResponse> addCustomer(@RequestBody AddCustomerHttpRequest message) throws GrpcStatusException {
        AddCustomerRequest addCustomerRequest = customerMapper.addCustomerHttpToGrpc(message);
        CustomerResponse customerResponse = customerGrpcClient.addCustomer(addCustomerRequest);
        CustomerHttpResponse httpResponse = customerMapper.customerResponseGrpcToHttp(customerResponse);
        return ResponseEntity.status(HttpStatus.CREATED).body(httpResponse);
    }

    @GetMapping("/api/customer/all")
    public ResponseEntity<List<CustomerHttpResponse>> allCustomers() {
        CustomerResponseList customerResponseList = customerGrpcClient.getAll(Empty.newBuilder().build());
        List<CustomerHttpResponse> customerHttpResponseList = customerMapper.allCustomersToHttp(customerResponseList);
        return ResponseEntity.ok(customerHttpResponseList);
    }



    // ** Order Domain ** //
    @PostMapping("/api/order/create")
    public ResponseEntity<Object> createOrder(@RequestBody CreateOrderHttpRequest request) throws GrpcStatusException {
        CreateOrderRequest createOrderRequest = orderMapper.httpToProtoCreate(request);
        OrderResponse orderResponse = orderGrpcClient.createOrder(createOrderRequest);
        OrderHttpResponse httpResponse = orderMapper.protoToHttpCreate(orderResponse);
        return ResponseEntity.status(HttpStatus.CREATED).body(httpResponse);
    }

    @PostMapping("/api/order/find")
    public ResponseEntity<Object> findOrder(@RequestBody @NonNull GetOrderHttpRequest request) throws GrpcStatusException {
        OrderResponse orderResponse = orderGrpcClient.getOrder(
                OrderRequest.newBuilder().setId(request.getId()).build()
        );
        OrderHttpResponse httpResponse = orderMapper.protoToHttpGet(orderResponse);
        return ResponseEntity.status(HttpStatus.FOUND).body(httpResponse);

    }


    // ** Shipping Domain ** //
    @PostMapping("api/shipment/find")
    public ResponseEntity<Object> findShipment(@RequestBody @NonNull GetShipmentHttpRequest request) throws GrpcStatusException {
        GetShipmentRequest shipmentRequest = GetShipmentRequest.newBuilder()
                .setId(request.getId())
                .build();
        GetShipmentResponse shipmentResponse = shippingGrpcClient.getShipment(shipmentRequest);
        ShipmentHttpResponse httpResponse = shipmentMapper.protoToHttpGet(shipmentResponse);
        return ResponseEntity.status(HttpStatus.FOUND).body(httpResponse);
    }

    @PostMapping("api/shipment/create")
    public ResponseEntity<Object> createShipment(@RequestBody CreateShipmentHttpRequest request) throws GrpcStatusException {
        CreateShipmentRequest createShipmentRequest = shipmentMapper.httpToProtoCreate(request);
        CreateShipmentResponse response = shippingGrpcClient.createShipment(createShipmentRequest);
        ShipmentHttpResponse httpResponse = shipmentMapper.protoToHttpCreate(response);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }





    @PostMapping("/authenticate")
    public ResponseEntity<String> login(@RequestBody @NonNull UserLoginRequest loginRequest) {
        try {
            Authentication authenticationRequest = UsernamePasswordAuthenticationToken.unauthenticated(
                    loginRequest.getEmail(), loginRequest.getPassword()
            );
            Authentication authenticationResponse = this.authenticationManager.authenticate(authenticationRequest);
            String token = jwtService.generateTokenWithRoles(authenticationResponse);
            return ResponseEntity.ok(token);
        }
        catch (AuthenticationException e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }
    }
}
