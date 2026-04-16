package com.derocode.grpc_rest_service.mapper;


import com.derocode.grpc_rest_service.http.product.AddProductHttpRequest;
import com.derocode.grpc_rest_service.http.product.GetProductHttpRequest;
import com.derocode.grpc_rest_service.http.product.ProductHttpResponse;
import com.derocode.product.AddProductRequest;
import com.derocode.product.ProductRequest;
import com.derocode.product.ProductResponse;
import org.mapstruct.CollectionMappingStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        collectionMappingStrategy = CollectionMappingStrategy.ADDER_PREFERRED,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface ProductMapper {

    AddProductRequest httpToProtoAdd(AddProductHttpRequest request);
    ProductHttpResponse protoToHttpAdd(ProductResponse request);

    ProductRequest httpToProtoGet(GetProductHttpRequest request);
    ProductHttpResponse protoToHttpGet(ProductResponse response);

}
