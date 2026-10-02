package com.amansingh.orderservice;

import feign.Response;
import feign.codec.ErrorDecoder;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ServerErrorException;

public class MyCustomProductClientErrorDecoder implements ErrorDecoder {

    private final ErrorDecoder defaultErrorDecoder = new Default();
    @Override
    public Exception decode(String methodKey, Response response) {
        HttpStatus statusCode = HttpStatus.valueOf(response.status());

        if(statusCode.is4xxClientError()){
            // We can have our Custom Exception
            return new BadRequestException("Client error");
        } else if(statusCode.is5xxServerError()){
            return new ServerErrorException("Server error",new Exception("Server error"));
        } else {
            return defaultErrorDecoder.decode(methodKey, response);
        }
    }
}
