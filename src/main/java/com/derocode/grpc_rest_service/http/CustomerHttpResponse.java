package com.derocode.grpc_rest_service.http;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerHttpResponse {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String street;
    private String houseNumber;
    private Integer zipCode;

}
