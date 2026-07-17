package com.fluxia.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.fluxia")
public class FluxiaApplication {

    public static void main(String[] args) {
        SpringApplication.run(FluxiaApplication.class, args);
    }
}