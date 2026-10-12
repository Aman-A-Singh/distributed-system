package com.amansingh.orderservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    @Autowired
    ProductClient productClient;

    @CustomRateLimiter(limit = 5, windowInSeconds = 60)
    public void invokeProductAPI(String id){
        String response = productClient.getProductById(id);
        System.out.println("Response from Product api call is :" + response);
    }

    public void rateLimitedFallback(String id,Throwable throwable){
       System.out.println("Rate Limit exceeded, Try Later");
    }
}
