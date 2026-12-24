package com.shopsphere.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

/** The JSON body accepted by POST /orders. */
public record OrderRequest(
        @NotEmpty(message = "an order needs at least one item")
        List<@Valid OrderLineRequest> items
) {
}
