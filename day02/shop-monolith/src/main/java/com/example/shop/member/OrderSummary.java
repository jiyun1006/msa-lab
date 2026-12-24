package com.example.shop.member;

public record OrderSummary(Long id, Long productId,
                           int quantity, int totalPrice) {
}