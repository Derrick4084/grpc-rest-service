package com.derocode.grpc_rest_service.http.customer;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddCustomerHttpRequest {
    private String firstName;
    private String lastName;
    private String email;
    private List<CustomerHttpAddress> addresses;
}


