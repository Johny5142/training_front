package com.example.shop

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController


@RestController
class ProductController {
    @GetMapping("/api/products")
    fun getProducts(@RequestParam(name = "category", required = false)
                     category: String?,
                        @RequestParam(name = "q", required = false)
                        q: String?

                     ): List<Product> {
        val search = q?.trim().orEmpty()
        if (category != null) {
            if (search.isEmpty()) {
                return products.filter { product -> product.category == category }
            } else {
                return products.filter { product ->
                    product.title.contains(search, ignoreCase = true)
                }

            }
        }
        return products
    }



    @GetMapping("/api/products/{id}")
    fun getProductById(@PathVariable id: String): ResponseEntity<Product> {
        val foundProduct = products.find { it.id == id }
        if (foundProduct != null) {
            return ResponseEntity.ok(foundProduct)
}else{
return ResponseEntity.notFound().build()}
    }
}