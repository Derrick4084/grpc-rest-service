package com.derocode.grpc_rest_service.http.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FindUserHttpRequest {
    private String username;
}
