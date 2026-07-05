package br.juma.spring_boot_essential.controller;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/V1/hello")

public class HelloWorld {
//    @GetMapping
//    public String hello() {
//        return "que cu";
//    }
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public String ola() {
        return "test!";
    }


}
