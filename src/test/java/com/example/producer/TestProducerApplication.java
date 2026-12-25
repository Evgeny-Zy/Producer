package com.example.producer;

import org.springframework.boot.SpringApplication;

public class TestProducerApplication {

    public static void main(String[] args) {
        SpringApplication.from(ProducerApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
