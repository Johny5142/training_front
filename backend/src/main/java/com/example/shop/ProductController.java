package com.example.shop;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class ProductController {
    @GetMapping("/api/products")
    public List<Product> getProducts(
            @RequestParam(name = "category", required = false) String category,
            @RequestParam(name = "minPrice", required = false) Integer minPrice,
            @RequestParam(name = "maxPrice", required = false) Integer maxPrice,
            @RequestParam(name = "sort",required = false) String sort,
            @RequestParam(name = "q", required = false) String q) {

        // Если q отсутствует, Spring передаёт null. Проверяем его до вызова strip().
        // Пробельный запрос после strip() тоже станет пустой строкой.
        String search = q == null ? "" : q.strip().toLowerCase(Locale.ROOT);

        // Каждый запрос начинает с полного каталога. Переменная result локальна.
        List<Product> result = Catalog.PRODUCTS;
        if (category != null) {
            // filter оставляет подходящие товары, а toList собирает их в новый список.
            result = result.stream()
                    .filter(product -> category.equals(product.category()))
                    .toList();
        }
        if (minPrice != null && maxPrice != null && maxPrice < minPrice) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Минимальная цена не должна быть выше максимальной цены"
            );
        }
        if ((minPrice != null && minPrice < 0) || (maxPrice != null && maxPrice < 0)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Цена не может быть отрицательной"
            );
        }
        if (minPrice != null) {
            result = result.stream()
                    .filter(product -> minPrice <= product.price())
                    .toList();
        }
        if (maxPrice != null) {
            result = result.stream()
                    .filter(product -> maxPrice >= product.price())
                    .toList();
        }
        if (!search.isEmpty()) {
            // Ищем среди уже отобранных товаров. Одинаковый регистр обеих строк
            // позволяет найти Air по запросу AIR независимо от языка системы.
            result = result.stream()
                    .filter(product -> product.title().toLowerCase(Locale.ROOT).contains(search))
                    .toList();
        }
        if ("price-asc".equals(sort)) {
            result = result.stream()
                    .sorted(Comparator.comparingInt(Product::price))
                    .toList();
        } else if ("price-desc".equals(sort)) {
            result = result.stream()
                    .sorted(Comparator.comparingInt(Product::price).reversed())
                    .toList();
            
        }else if(sort != null){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "По такому параметру нельзя сортировать"
            );
        }

        // Для пустой выборки Spring вернёт 200 и JSON-массив [].
        return result;
    }

    @GetMapping("/api/products/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable("id") String id) {
        // Здесь нужен один конкретный товар. Если его нет, возвращаем 404.
        for (Product product : Catalog.PRODUCTS) {
            if (product.id().equals(id)) {
                return ResponseEntity.ok(product);
            }
        }
        return ResponseEntity.notFound().build();
    }
}
