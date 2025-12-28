package com.example.api_gateway.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MetricService {

    @Autowired
    public MetricService(){
        //nothing yet
    }

    public boolean getMetrics(){
        System.out.println("Requested metrics");
        return true;
    }
}
