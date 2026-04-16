package com.derocode.grpc_rest_service.mapper;



import com.derocode.grpc_rest_service.http.shipping.CreateShipmentHttpRequest;
import com.derocode.grpc_rest_service.http.shipping.GetShipmentHttpRequest;
import com.derocode.grpc_rest_service.http.shipping.ShipmentHttpResponse;
import com.derocode.shipping.*;
import lombok.NonNull;
import org.mapstruct.*;

@Mapper(componentModel = "spring",
        collectionMappingStrategy = CollectionMappingStrategy.ADDER_PREFERRED,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface ShipmentMapper {

    default CreateShipmentRequest httpToProtoCreate(@NonNull CreateShipmentHttpRequest request) {
        return CreateShipmentRequest.newBuilder()
                .setOrderId(request.getOrderId())
                .setCustomerId(request.getCustomerId())
                .setShippingMethod(ShippingMethod.valueOf(request.getShippingMethod()))
                .setCarrier(ShippingCarrier.valueOf(request.getCarrier()))
                .build();
    }
    ShipmentHttpResponse protoToHttpCreate(CreateShipmentResponse createShipmentResponse);


    default GetShipmentRequest httpToProtoGet(@NonNull GetShipmentHttpRequest request) {
        return GetShipmentRequest.newBuilder().setId(Long.valueOf(request.getId())).build();
    }
    ShipmentHttpResponse protoToHttpGet(@NonNull GetShipmentResponse response);

}

