package com.amansingh.productservice;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    @GetMapping("/{id}")
    public String getProduct(@PathVariable String id) {
        return "Product fetched with id: " + id;
    }

    @PutMapping("/update/{id")
    public String createProduct(
            @PathVariable String id,
            @RequestBody Product product,
            @RequestParam("sendMail") boolean sendMail,
            @RequestHeader("X-Coding-ID") String unique
    ) {
        return "Product Created Successfully";
    }
}
