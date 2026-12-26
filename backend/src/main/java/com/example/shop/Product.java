package com.example.shop;

import java.util.Map;

// Для каждого поля record создаёт метод чтения, например title() и price().
public record Product(
        String id, String title, String category, String brand,
        int price, int oldPrice, double rating, int reviews,
        String image, String description, boolean inStock,
        Map<String, String> specifications
) {}
