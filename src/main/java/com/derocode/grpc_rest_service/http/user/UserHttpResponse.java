package com.derocode.grpc_rest_service.http.user;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserHttpResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String userName;
    private String role;
}
