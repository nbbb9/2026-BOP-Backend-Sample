package org.bop.api.example.dto;

public record ExampleRequest(
        String email,
        String name,
        String password
) {
}