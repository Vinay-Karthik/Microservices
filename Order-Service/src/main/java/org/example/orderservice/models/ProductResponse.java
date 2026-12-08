package org.example.orderservice.models;

public record ProductResponse(
        Long id,
        String name,
        Double price
) {}
