package com.adso14.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerApi {
    
    @GetMapping("/hola")
    public String getHola() {
        return new String("Hola");
    }
}
