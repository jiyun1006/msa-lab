package com.example.shop.order;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


// 주문 API. POST /orders, GET /orders?memberId=1
@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    // TODO 2-4-1. OrderService를 주입받는다
    private final OrderService orderService;

    // TODO 2-4-2. 주문 생성: POST /orders, 요청 본문은 OrderRequest(검증 포함), 응답 상태 201
    @PostMapping
    public ResponseEntity<OrderResponse> create(@Valid @RequestBody OrderRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
        .body(orderService.create(request));
    }
    // TODO 2-4-3. 회원별 주문 조회: GET /orders?memberId=1
    @GetMapping
    public ResponseEntity<List<OrderResponse>> listByMember(@RequestParam Long memberId){
        return ResponseEntity.ok(orderService.listByMember(memberId));
    }
}
