package com.derocode.grpc_rest_service.http.product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetProductHttpRequest {
    private Integer id;
}
