package com.amansingh.orderservice;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    @Autowired
    ProductClient productClient;

    @CircuitBreaker(name="productService", fallbackMethod = "fallback")
    public void invokeProductAPI(String id) {
       productClient.getProductById(id);
    }

    public void fallback(Throwable ex) {
        System.err.println("not able to invoke product service");
    }

}
