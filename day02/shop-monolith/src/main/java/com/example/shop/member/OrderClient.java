package com.example.shop.member;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class OrderClient {
    private final RestClient client;

    public OrderClient(@Value("${shop.order-service.url}") String url) {
        this.client = RestClient.create(url);
    }
    public List<OrderSummary> listByMember(Long memberId) {
        return client.get().uri("/orders?memberId={id}", memberId)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }
}