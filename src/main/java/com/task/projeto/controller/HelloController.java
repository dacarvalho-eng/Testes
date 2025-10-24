package com.task.projeto.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello() {
    	
    String nome;
    
    nome = "Davi";
    
    return ("Olá, " + nome);
    
    
    }
}
