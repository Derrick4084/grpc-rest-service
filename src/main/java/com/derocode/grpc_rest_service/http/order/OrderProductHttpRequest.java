package com.derocode.grpc_rest_service.http.order;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderProductHttpRequest {
    private Integer id;
    private Integer quantity;
}
