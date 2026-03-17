package com.adso.api.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

@Service
public class OperacionService {
    
    public String getHello(String name) {
        return "Hola "+name+", Bienvenido al sitio Web de SpringBoot, creado por Juan Gabriel Serrano Anaya, de ADSO-14";
    }

    public String getHelloDate(String name) {
        return "Hola "+name+", Bienvenido al sitio Web de SpringBoot, hoy es: "+ new Date();
    }
}
