package com.example.demo.service;

import com.example.demo.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    // 模擬資料庫
    private final List<Product> productStorage = new ArrayList<>();

    public ProductService() {
        // 預設建立兩筆模擬資料
        productStorage.add(new Product(1L, "iPhone 15", 29900.0));
        productStorage.add(new Product(2L, "MacBook Pro", 59900.0));
    }

    // 查詢所有商品
    public List<Product> getAllProducts() {
        return productStorage;
    }

    // 依 ID 查詢商品
    public Optional<Product> getProductById(Long id) {
        return productStorage.stream()
                .filter(p -> p.id().equals(id))
                .findFirst();
    }

    // 新增商品
    public Product createProduct(Product product) {
        // 模擬自動遞增 ID
        long newId = productStorage.size() + 1;
        Product savedProduct = new Product(newId, product.name(), product.price());
        productStorage.add(savedProduct);
        return savedProduct;
    }
}