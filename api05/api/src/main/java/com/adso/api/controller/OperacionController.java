package com.adso.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.adso.api.service.OperacionService;


@RestController
public class OperacionController {
    
    private OperacionService operacionService;
    public OperacionController(OperacionService operacionService) {
        this.operacionService = operacionService;
    }

    @GetMapping("/hello/{name}")
    public String getHello(@PathVariable String name) {
        return operacionService.getHello(name);
    }
}
