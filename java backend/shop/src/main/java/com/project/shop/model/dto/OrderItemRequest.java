package com.project.shop.model.dto;

import java.math.BigDecimal;

public record OrderItemRequest(
        int productId,
        int quantity
) {}