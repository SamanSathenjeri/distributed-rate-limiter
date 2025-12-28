package com.example.api_gateway.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.api_gateway.services.MetricService;
import com.example.api_gateway.services.RequestService;

@RestController
public class Controller {

    private MetricService metricService;
    private RequestService requestService;

    @Autowired
    public Controller(MetricService metricService, RequestService requestService){
        this.metricService = metricService;
        this.requestService = requestService;
    }

    @PostMapping("/api/v1/request")
    public ResponseEntity<?> makeRequest(){
        return ResponseEntity.ok(this.requestService.makeRequest());
    }

    @GetMapping("/metrics")
    public ResponseEntity<?> getMetrics(){
        return ResponseEntity.ok(this.metricService.getMetrics());
    }
}
