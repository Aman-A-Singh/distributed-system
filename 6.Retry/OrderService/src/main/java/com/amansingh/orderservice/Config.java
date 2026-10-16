package com.amansingh.orderservice;


import io.github.resilience4j.core.IntervalFunction;
import io.github.resilience4j.retry.Retry;
import io.github.resilience4j.retry.RetryConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {

    @Bean
    public Retry customRetry() {
        IntervalFunction fibonacciInterval = attempt ->{
            return 2000L;
        };

        RetryConfig config = RetryConfig.custom()
                .maxAttempts(4)
                .intervalFunction(fibonacciInterval)
                .retryExceptions(Exception.class)
                .build();
        return Retry.of("customRetry", config);
    }
}
