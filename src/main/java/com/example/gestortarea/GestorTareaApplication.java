package com.example.gestortarea;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class GestorTareaApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestorTareaApplication.class, args);
    }

}
