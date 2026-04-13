package com.derocode.grpc_rest_service.http;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Address {
    private String houseNumber;
    private String street;
    private String city;
    private String state;
    private String zipCode;
}
