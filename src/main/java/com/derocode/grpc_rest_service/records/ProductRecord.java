package com.derocode.grpc_rest_service.records;

import java.math.BigDecimal;

public record ProductRecord(
    Long id,
    String name,
    String description,
    Double availableQuantity,
    BigDecimal price,
    Long categoryId,
    String categoryName
) {
}
