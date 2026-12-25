package com.example.producer.producer.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class OrderEvent {
    private UUID uuid;
    private String email;
    private String title;
    private Integer amount;
}
