package org.example.ptit_cntt1_it211_session08_ex1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record StockRequest(
        @NotBlank(message = "SKU must not be blank")
        String sku,
        @Positive(message = "Quantity must be greater than 0")
        Integer quantity
) {
}
