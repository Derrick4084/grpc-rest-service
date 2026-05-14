package com.derocode.grpc_rest_service.http.customer;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerHttpRequestByEmail {
    private String email;
}
