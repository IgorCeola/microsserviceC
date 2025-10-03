package com.example.microsserviceC;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/service-c")
public class ServiceCController {

    //curl -X POST http://localhost:8083/service-c/fail/on

    private boolean fail = false;

    @GetMapping("/info")
    public String getInfo() {
        if (fail) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, 
                    "Serviço C foi desligado manualmente!"
            );
        }
        return "Dados vindos do Serviço C";
    }

    @PostMapping("/fail/on")
    public String enableFail() {
        this.fail = true;
        return "Serviço C configurado para falhar!";
    }

    @PostMapping("/fail/off")
    public String disableFail() {
        this.fail = false;
        return "Serviço C voltou ao normal!";
    }
}

