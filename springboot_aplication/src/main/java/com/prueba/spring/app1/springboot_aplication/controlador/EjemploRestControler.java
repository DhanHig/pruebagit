package com.prueba.spring.app1.springboot_aplication.controlador;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
public class EjemploRestControler {   

    @GetMapping("/detalles_info")
 

    public String info(Map<String, Object>modelo){
        modelo.put("titulo", "Servidor en linea");
        modelo.put("Servidor", "Informacionconfig");
        modelo.put("ip", "192.187.1.1.");

        return "detalles_info";
    }


}
