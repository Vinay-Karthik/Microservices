package org.example.productservice.models;

public record ProductResponse(
        Long id,
        String name,
        Double price
) {}
