package com.derocode.grpc_rest_service.mapper;


import com.derocode.grpc_rest_service.http.order.CreateOrderHttpRequest;
import com.derocode.grpc_rest_service.http.order.GetOrderHttpRequest;
import com.derocode.grpc_rest_service.http.order.OrderHttpResponse;
import com.derocode.grpc_rest_service.http.order.OrderProductHttpResponse;
import com.derocode.order.*;
import org.jspecify.annotations.NonNull;
import org.mapstruct.CollectionMappingStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.math.BigDecimal;
import java.util.List;

@Mapper(componentModel = "spring",
        collectionMappingStrategy = CollectionMappingStrategy.ADDER_PREFERRED,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface OrderMapper {
    default OrderHttpResponse protoToHttpGet(@NonNull OrderResponse orderResponse){
        List<OrderProductHttpResponse> products = orderResponse.getProductsList()
                .stream().map(product -> new OrderProductHttpResponse(
                        product.getName(),
                        BigDecimal.valueOf(product.getPrice()),
                        product.getQuantity()
                ))
                .toList();
        return new OrderHttpResponse(
                orderResponse.getOrderId(),
                orderResponse.getReference(),
                orderResponse.getStatus(),
                orderResponse.getTotalAmount(),
                orderResponse.getPaymentMethod(),
                orderResponse.getCustomerId(),
                orderResponse.getOrderDate(),
                products
        );
    }

    default OrderRequest httpToProtoGet(@NonNull GetOrderHttpRequest request) {
        return OrderRequest.newBuilder().setId(request.getId()).build();
    }

    default OrderHttpResponse protoToHttpCreate(@NonNull OrderResponse createOrderResponse) {
        List<OrderProductHttpResponse> products = createOrderResponse.getProductsList()
                .stream().map(product -> new OrderProductHttpResponse(
                        product.getName(),
                        BigDecimal.valueOf(product.getPrice()),
                        product.getQuantity()
                ))
                .toList();

        return new OrderHttpResponse(
                createOrderResponse.getOrderId(),
                createOrderResponse.getReference(),
                createOrderResponse.getStatus(),
                createOrderResponse.getTotalAmount(),
                createOrderResponse.getPaymentMethod(),
                createOrderResponse.getCustomerId(),
                createOrderResponse.getOrderDate(),
                products
        );
    }

    default CreateOrderRequest httpToProtoCreate(@NonNull CreateOrderHttpRequest request) {

        CreateOrderRequest.Builder builder = CreateOrderRequest.newBuilder()
                .setCustomerId(request.getCustomerId())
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
