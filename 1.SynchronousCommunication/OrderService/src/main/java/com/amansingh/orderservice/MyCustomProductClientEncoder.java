package com.amansingh.orderservice;

import feign.RequestTemplate;
import feign.codec.EncodeException;
import feign.codec.Encoder;
import tools.jackson.databind.ObjectMapper;

import java.lang.reflect.Type;

public class MyCustomProductClientEncoder implements Encoder {
    @Override
    public void encode(Object object, Type type, RequestTemplate requestTemplate) throws EncodeException {
        // Manually converting object to JSON
        try{
            String jsonString = new ObjectMapper().writeValueAsString(object);
            requestTemplate.body(jsonString);
        } catch(Exception e){
            throw new EncodeException(e.getMessage());
        }
    }
}
