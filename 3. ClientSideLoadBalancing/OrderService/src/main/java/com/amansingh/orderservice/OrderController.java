package com.amansingh.orderservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    RestTemplate restTemplate;

    @Value("${product.service.baseurl}")
    String productServiceBaseUrl;

    @GetMapping("/{id}")
    public ResponseEntity<String> getOrder(@PathVariable String id) {
        callProductAPI(id);
        return ResponseEntity.ok("order call successful");
    }

    public void callProductAPI(String id) {

        String response = restTemplate.getForObject(productServiceBaseUrl + "/products/" + id, String.class);

        System.out.println(response);
    }

}
