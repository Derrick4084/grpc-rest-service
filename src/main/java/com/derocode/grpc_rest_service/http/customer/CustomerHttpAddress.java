package com.derocode.grpc_rest_service.http.customer;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerHttpAddress {
    private String houseNumber;
    private String street;
    private String city;
    private String state;
    private String zipCode;
}
