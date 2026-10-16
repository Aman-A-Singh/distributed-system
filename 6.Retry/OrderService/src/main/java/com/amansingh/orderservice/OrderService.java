package com.amansingh.orderservice;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class OrderService {

    @Autowired
    ProductClient productClient;

    @Retry(name = "productService", fallbackMethod = "productFallback")
    public void invokeProductAPI(String id){
        String response ="";
        try {
            response = productClient.getProductById(id);
        } catch (Exception e){
            System.err.println("Error getting product");
            throw e;
        }
        System.out.println("Response from product api call:"+response);
    }

    public  void productFallback(String id,Throwable throwable){
        System.out.println("Product service is busy");
    }
}
