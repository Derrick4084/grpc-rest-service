package com.derocode.grpc_rest_service.http.user;

import com.derocode.grpc_rest_service.http.customer.CustomerHttpAddress;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserHttpRequest {
        private String firstName;
        private String lastName;
        private String email;
        private String password;
        private String role;
}
