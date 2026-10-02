package com.amansingh.orderservice;

import com.amansingh.orderservice.models.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(
        name = "product-service",
        url= "${feign.client.product-service.url}",
        configuration = ProductClientConfig.class
)
public interface ProductClient {

    @GetMapping("/products/{id}")
    String getProductById(@PathVariable String id);

    @PutMapping("/update/{id")
    Product updateProduct(
            @PathVariable String id,
            @RequestParam("sendMail") boolean sendMail,
            @RequestHeader("X-Coding-ID") String unique,
            @RequestBody Product updatedProduct
    );

}
