package com.example.shop.product;

import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

// 상품 API. GET /products, GET /products/{id}, POST /products
@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public List<ProductResponse> list() {
        return productService.list();
    }

    @GetMapping("/{id}")
    public ProductResponse get(@PathVariable Long id) {
        return productService.get(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse register(@Valid @RequestBody ProductRequest req) {
        return productService.register(req);
    }

    @PatchMapping("/{id}/decrease")
    public ProductResponse decrease(@PathVariable Long id, @RequestParam int quantity){
        return productService.decrease(id, quantity);
    }
}
