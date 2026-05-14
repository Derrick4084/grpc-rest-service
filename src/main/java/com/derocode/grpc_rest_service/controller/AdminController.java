package com.derocode.grpc_rest_service.controller;


import com.derocode.customer.Empty;
import com.derocode.grpc_rest_service.clients.CustomerGrpcClient;
import com.derocode.grpc_rest_service.clients.ProductGrpcClient;
import com.derocode.grpc_rest_service.handlers.GrpcStatusException;
import com.derocode.grpc_rest_service.http.product.AddProductHttpRequest;
import com.derocode.grpc_rest_service.http.product.ProductHttpResponse;
import com.derocode.grpc_rest_service.http.user.CreateUserHttpRequest;
import com.derocode.grpc_rest_service.http.user.FindUserHttpRequest;
import com.derocode.grpc_rest_service.http.user.UserHttpResponse;
import com.derocode.grpc_rest_service.mapper.CustomerMapperImpl;
import com.derocode.grpc_rest_service.mapper.ProductMapperImpl;
import com.derocode.grpc_rest_service.mapper.UserMapperImpl;
import com.derocode.grpc_rest_service.services.UserService;
import com.derocode.product.AddProductRequest;
import com.derocode.product.ProductRequestByName;
import com.derocode.product.ProductResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@AllArgsConstructor
public class AdminController {

    private final ProductMapperImpl productMapper;
    private final UserMapperImpl userMapper;
    private final CustomerMapperImpl customerMapper;
    private final ProductGrpcClient productGrpcClient;
    private final CustomerGrpcClient customerGrpcClient;
    private final UserService userService;


    @PostMapping("/adm/user/add")
    public ResponseEntity<Object> createUser(@RequestBody CreateUserHttpRequest request) {
        UserHttpResponse response = userService.addNewUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/adm/user/find")
    public ResponseEntity<Object> findUser(@RequestBody FindUserHttpRequest request) {
        UserHttpResponse findUser = userService.findUser(request);
        return ResponseEntity.status(HttpStatus.FOUND).body(findUser);
    }

    @PostMapping("/adm/product/add")
    public ResponseEntity<Object> addProduct(@RequestBody AddProductHttpRequest message) throws GrpcStatusException {
        AddProductRequest request = productMapper.httpToProtoAdd(message);
        ProductResponse response = productGrpcClient.addProduct(request);
        ProductHttpResponse httpResponse = productMapper.protoToHttpAdd(response);
        return ResponseEntity.ok(httpResponse);
    }



//    @PostMapping("/adm/customer/delete")
//    public ResponseEntity<CustomerHttpResponse> deleteCustomer(@RequestBody GetCustomerHttpRequest request) {
//        CustomerRequest customerRequest = customerMapper.httpToProtoGet(request);
//        Empty customerResponse = customerGrpcClient.deleteCustomer(customerRequest);
//        CustomerHttpResponse customerHttpResponse = customerMapper.protoToHttpAdd(customerResponse);
//        return ResponseEntity.ok(customerHttpResponse);
//    }




}
