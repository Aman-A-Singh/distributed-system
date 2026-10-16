package com.amansingh.orderservice;


import io.github.resilience4j.retry.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    @Autowired
    ProductClient productClient;

    @Autowired
    Retry customRetry;

    public void invokeProductAPI(String id) {
        try {
            customRetry.executeSupplier(() -> {
                        System.out.println("calling product service");
                        return productClient.getProductById(id);
                    }
            );
        } catch (Exception e) {
            System.err.println("all retries failed");
            throw e;
        }
    }

}
