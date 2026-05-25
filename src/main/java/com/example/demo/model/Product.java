package com.example.demo.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// 使用 Java Record，自動生成 getter, equals, hashCode, toString，程式碼極簡
public record Product(
        Long id,

        @NotBlank(message = "商品名稱不能為空")
        String name,

        @NotNull(message = "價格不能為空")
        @Min(value = 0, message = "價格不能小於 0")
        Double price
) {}