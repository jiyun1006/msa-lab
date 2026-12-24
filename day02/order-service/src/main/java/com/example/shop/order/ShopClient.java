package com.example.shop.order;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class ShopClient {          // 회원·상품 호출을 한곳에
    private final RestClient client;

    public ShopClient(@Value("${shop.monolith.url}") String url) {
        this.client = RestClient.create(url);
    }
    public MemberResponse member(Long id) {
        return client.get().uri("/members/{id}", id)
                .retrieve().body(MemberResponse.class);
    }
    public ProductResponse product(Long id) {
        return client.get().uri("/products/{id}", id)
                .retrieve().body(ProductResponse.class);
    }
    public void decrease(Long id, int quantity) {
        client.patch().uri("/products/{id}/decrease?quantity={q}", id, quantity)
                .retrieve().toBodilessEntity();
    }
}