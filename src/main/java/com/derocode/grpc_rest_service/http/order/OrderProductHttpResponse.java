package com.derocode.grpc_rest_service.http.order;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderProductHttpResponse {

    private String name;
    private BigDecimal price;
    private Double quantity;

}
