package com.amansingh.orderservice;


import io.github.resilience4j.retry.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    @Autowired
    ProductClient productClient;


    public void invokeProductAPI(String id) {
       productClient.getProductById(id);
    }

}
