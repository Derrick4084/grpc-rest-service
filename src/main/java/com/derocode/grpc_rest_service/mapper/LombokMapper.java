package com.derocode.grpc_rest_service.mapper;

import com.derocode.customer.AddCustomerRequest;
import com.derocode.customer.CustomerResponse;
import com.derocode.grpc_rest_service.http.*;
import com.derocode.order.OrderRequest;
import com.derocode.order.OrderResponse;
import com.derocode.product.AddProductRequest;
import com.derocode.product.ProductResponse;
import org.mapstruct.CollectionMappingStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", collectionMappingStrategy = CollectionMappingStrategy.ADDER_PREFERRED)
public interface LombokMapper {

    ProductHttpResponse productResponseToHttp(ProductResponse request);

    AddProductRequest productRequestToGrpc(AddProductHttpRequest request);

    CustomerHttpResponse customerResponseToHttp(CustomerResponse response);

    AddCustomerRequest customerHttpRequestToGrpc(AddCustomerHttpRequest request);

    @Mapping(target = "productsList", source = "products")
    OrderRequest orderHttpRequestToGrpc(CreateOrderHttpRequest request);

    OrderHttpResponse orderResponseToHttp(OrderResponse response);


}
