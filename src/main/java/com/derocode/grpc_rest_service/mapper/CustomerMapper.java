package com.derocode.grpc_rest_service.mapper;


import com.derocode.customer.*;
import com.derocode.grpc_rest_service.http.customer.AddCustomerHttpRequest;
import com.derocode.grpc_rest_service.http.customer.CustomerHttpAddress;
import com.derocode.grpc_rest_service.http.customer.GetCustomerHttpRequest;
import com.derocode.grpc_rest_service.http.customer.CustomerHttpResponse;
import org.jspecify.annotations.NonNull;
import org.mapstruct.CollectionMappingStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",
        collectionMappingStrategy = CollectionMappingStrategy.ADDER_PREFERRED,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface CustomerMapper {

    default AddCustomerRequest httpToProtoAdd(@NonNull AddCustomerHttpRequest request) {
        List<AddCustomerAddress> addresses = request.getAddresses()
                .stream().map(cha ->
                        AddCustomerAddress.newBuilder()
                                .setHouseNumber(cha.getHouseNumber())
                                .setStreet(cha.getStreet())
                                .setCity(cha.getCity())
                                .setState(cha.getState())
                                .setZipCode(cha.getZipCode())
                                .build())
                .toList();
        return AddCustomerRequest.newBuilder()
                .setFirstName(request.getFirstName())
                .setLastName(request.getFirstName())
                .setEmail(request.getEmail())
                .addAllAddresses(addresses)
                .build();
    }
    default CustomerRequest httpToProtoGet(@NonNull GetCustomerHttpRequest request) {
        return CustomerRequest.newBuilder().setId(request.getId()).build();
    }


    default CustomerHttpResponse protoToHttpAdd(@NonNull CustomerResponse response) {
        List<CustomerHttpAddress> addresses = response.getAddressesList()
                .stream().map(cra ->
                        new CustomerHttpAddress(
                                cra.getHouseNumber(),
                                cra.getStreet(),
                                cra.getCity(),
                                cra.getState(),
                                cra.getZipCode()
                        ))
                .toList();
        return new CustomerHttpResponse(
                response.getId(),
                response.getFirstName(),
                response.getLastName(),
                response.getEmail(),
                addresses
        );
    }
}
