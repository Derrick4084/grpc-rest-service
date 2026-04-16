package com.derocode.grpc_rest_service.http.customer;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerHttpResponse {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private List<CustomerHttpAddress> addresses;
}
