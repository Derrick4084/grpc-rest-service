package com.derocode.grpc_rest_service.mapper;

import com.derocode.customer.AddCustomerRequest;
import com.derocode.customer.CustomerResponse;
import com.derocode.grpc_rest_service.http.*;
import com.derocode.order.CreateOrderProductRequest;
import com.derocode.order.CreateOrderRequest;
import com.derocode.order.CreateOrderResponse;
import com.derocode.order.OrderResponse;
import com.derocode.product.AddProductRequest;
import com.derocode.product.ProductResponse;
import org.mapstruct.CollectionMappingStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", collectionMappingStrategy = CollectionMappingStrategy.ADDER_PREFERRED, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface LombokMapper {

    ProductHttpResponse productResponseToHttp(ProductResponse request);

    AddProductRequest productRequestToGrpc(AddProductHttpRequest request);

    CustomerHttpResponse customerResponseToHttp(CustomerResponse response);

    AddCustomerRequest customerHttpRequestToGrpc(AddCustomerHttpRequest request);

    default GetOrderHttpResponse toGetOrderHttpResponse(OrderResponse orderResponse){
        List<OrderProductHttpResponse> products = orderResponse.getProductsList()
                .stream().map(product -> new OrderProductHttpResponse(
                        product.getName(),
                        product.getPrice(),
                        product.getQuantity()
                ))
                .toList();
        return new GetOrderHttpResponse(
                orderResponse.getOrderId(),
                orderResponse.getReference(),
                orderResponse.getTotalAmount(),
                orderResponse.getPaymentMethod(),
                orderResponse.getCustomerId(),
                orderResponse.getOrderDate(),
                products
        );
    };


    default CreateOrderHttpResponse toCreateOrderHttpResponse(CreateOrderResponse createOrderResponse) {
        List<OrderProductHttpResponse> products = createOrderResponse.getProductsList()
                .stream().map(product -> new OrderProductHttpResponse(
                        product.getName(),
                        product.getPrice(),
                        product.getQuantity()
                ))
                .toList();

        return new CreateOrderHttpResponse(
               createOrderResponse.getOrderId(),
               createOrderResponse.getReference(),
               createOrderResponse.getTotalAmount(),
               createOrderResponse.getPaymentMethod(),
               createOrderResponse.getCustomerId(),
               createOrderResponse.getOrderDate(),
                products
       );
    };


    default CreateOrderRequest toCreateOrderRequest(CreateOrderHttpRequest request) {

        CreateOrderRequest.Builder builder = CreateOrderRequest.newBuilder()
                .setCustomerId(request.getCustomerId())
                .setReference(request.getReference())
                .setPaymentMethod(request.getPaymentMethod());
        List<CreateOrderProductRequest> products = request.getProducts()
                .stream().map(item -> CreateOrderProductRequest
                        .newBuilder()
                        .setProductId(item.getId())
                        .setQuantity(item.getQuantity()).build())
                .toList();
        builder.addAllProducts(products);
        return builder.build();

    }


}
