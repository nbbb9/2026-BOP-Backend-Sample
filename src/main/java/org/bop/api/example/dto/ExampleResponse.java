package org.bop.api.example.dto;

import org.bop.api.example.Example;

public record ExampleResponse(
        String id,
        String name,
        String email,
        String password
) {

    public static ExampleResponse toResponse(Example ex){
        return new ExampleResponse(
                ex.getId().toString(),
                ex.getName(),
                ex.getEmail(),
                ex.getPassword()
        );
    }

}