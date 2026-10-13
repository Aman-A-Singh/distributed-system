package com.amansingh.productservice;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    @GetMapping("/{id}")
    public String getProduct(@PathVariable String id) {
        try {
            Thread.sleep(10000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return "Product fetched with id: " + id;
    }

    @PutMapping("/update/{id}")
    public String createProduct(
            @PathVariable String id,
            @RequestBody Product product
    ) {
        return "Product Created Successfully";
    }
}
