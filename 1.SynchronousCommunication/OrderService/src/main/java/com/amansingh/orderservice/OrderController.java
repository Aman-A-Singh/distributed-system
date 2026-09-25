package com.amansingh.orderservice;

import com.amansingh.orderservice.models.ProductEntity;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.nio.charset.Charset;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final RestClient restClient;

    public OrderController(RestClient restClient) {
        this.restClient = restClient;
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getOrder(@PathVariable String id) {
        String responseObj = restClient
                .get()
                .uri("http://localhost:8082/products/" + id)
                .accept(MediaType.APPLICATION_JSON)
                .header("X-Custom-Header", "xyz")
                .retrieve()
                //Exception Handling
                .onStatus(response-> {
                    if(response.getStatusCode().is4xxClientError()){
                        throw new InternalError("Invalid request passed");
                    } else if(response.getStatusCode().is5xxServerError()){
                        throw new NullPointerException("Something went wrong");
                    }
                    return false;
                })
                .body(String.class);
        System.out.println("Response: " + responseObj);
        return ResponseEntity.ok("order call successful");
    }

    //If we want full control over Response Building and Exceptio handling
    @GetMapping("/{id}")
    public ResponseEntity<String> getOrderExchange(@PathVariable String id) {
        String responseObj = restClient
                .get()
                .uri("http://localhost:8082/products/" + id)
                .exchange((request,response)-> {
                    if(response.getStatusCode().is4xxClientError()){
                        throw new InternalError("Invalid request passed");
                    } else if(response.getStatusCode().is5xxServerError()){
                        throw new NullPointerException("Something went wrong");
                    }
                    return StreamUtils.copyToString(response.getBody(), Charset.defaultCharset());
                });

        System.out.println("Response: " + responseObj);
        return ResponseEntity.ok("order call successful");
    }


    public ResponseEntity<String> createOrder() {
        ResponseEntity<ProductEntity> response = restClient
                .post()
                .uri("https://localhost:8082/products/create")
                .accept(MediaType.APPLICATION_JSON)
                .header("X-Custom-Header", "xyz")
                .retrieve()
                .toEntity(ProductEntity.class);
        System.out.println("Response: " + response);
        return ResponseEntity.ok("order call successful");
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteOrder(@PathVariable String id){
        ResponseEntity<Void> response = restClient
                .delete()
                .uri("http://localhost:8082/products/" + id)
                .retrieve()
                .toBodilessEntity();
        System.out.println("Response: " + response);
        return ResponseEntity.ok("order call successful");
    }


}
