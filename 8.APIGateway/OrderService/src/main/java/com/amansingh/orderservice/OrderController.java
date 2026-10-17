package com.amansingh.orderservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

  @GetMapping("/{id}")
    public ResponseEntity<String> getOrder(@PathVariable String id) {
      return ResponseEntity.ok().body("fetch the order details with ID: " + id);
  }
}
