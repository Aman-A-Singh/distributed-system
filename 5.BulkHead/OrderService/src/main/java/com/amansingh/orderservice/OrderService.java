package com.amansingh.orderservice;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    @Autowired
    ProductClient productClient;

    @Bulkhead(name = "productService",type = Bulkhead.Type.SEMAPHORE, fallbackMethod = "productFallback")
    public void invokeProductAPI(String id){
        String response = productClient.getProductById(id);
        System.out.println("Response from Product api call is :" + response);
    }

    public void productFallback(String id,Throwable throwable){
        System.out.println("Fallback from Product api call is :" + throwable.getMessage());
    }
}
