package com.amansingh.orderservice;

import com.amansingh.orderservice.models.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final ProductClient productClient;

    public OrderController(ProductClient productClient) {
        this.productClient = productClient;
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getOrder(@PathVariable String id) {
        String responseFromProductAPI = productClient.getProductById(id);
        System.out.println("Response: " + responseFromProductAPI);
        return ResponseEntity.ok("order call successful");
    }


}
