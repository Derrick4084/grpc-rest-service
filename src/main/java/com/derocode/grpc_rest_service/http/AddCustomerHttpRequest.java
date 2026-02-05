package com.derocode.grpc_rest_service.http;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddCustomerHttpRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String street;
    private String houseNumber;
    private Integer zipCode;
}
