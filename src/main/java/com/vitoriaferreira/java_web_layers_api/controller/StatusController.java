package com.vitoriaferreira.java_web_layers_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/*  diz ao spring, que essa classe define rotas HTTP, e tudo que os métodos retornarem
vira o corpo da resposta automaticamente */
@RestController
public class StatusController {
    @GetMapping("/status") // Spring ao Tomcat: quando chegar um GET em /status, chama ese metodo
    public String status() {
        return "API no ar"; // retorn via corpo da requisição
    }
}
