package com.amansingh.orderservice;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class OrderService {

    @Autowired
    ProductClient productClient;

    @Bulkhead(name = "productService",type = Bulkhead.Type.THREADPOOL, fallbackMethod = "productFallback")
    public CompletableFuture<String> invokeProductAPI(String id){
        System.out.println("Thread name is "+Thread.currentThread().getName());
       return CompletableFuture.completedFuture(productClient.getProductById(id));
    }

    public  CompletableFuture<String>  productFallback(String id,Throwable throwable){
        System.out.println("Product service is busy");
        return CompletableFuture.completedFuture("Fallback from Product api call is :" + throwable.getMessage());
    }
}
