package com.example.api_gateway.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RequestService {
    
    @Autowired
    public RequestService(){
        //nothing yet
    }

    public boolean makeRequest(){
        System.out.println("request made");
        return true;
    }
}
