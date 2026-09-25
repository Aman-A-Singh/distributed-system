package com.amansingh.productservice;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    @GetMapping("/{id}")
    public String getProduct(@PathVariable String id) {
        return "Product fetched with id: " + id;
    }

    @PostMapping("/create")
    public String createProduct() {
        return "Product Created Successfully";
    }
}
