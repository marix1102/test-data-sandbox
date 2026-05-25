package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products") // 統一路由前綴
public class ProductController {

    private final ProductService productService;

    // 構造函數注入
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // 1. GET: 獲取所有商品 (http://localhost:8080/api/products)
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {

        return ResponseEntity.ok(productService.getAllProducts());
    }

    // 2. GET: 依 ID 獲取單一商品 (http://localhost:8080/api/products/1)
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build()); // 找不到回傳 404
    }

    // 3. POST: 新增商品 (http://localhost:8080/api/products)
    // @Valid 會觸發 Product Record 裡的 @NotBlank 與 @Min 驗證
    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody Product product) {
        Product created = productService.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(created); // 回傳 201 Created
    }
}