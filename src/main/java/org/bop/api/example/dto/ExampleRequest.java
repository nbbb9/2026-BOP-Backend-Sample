package org.bop.api.example.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record ExampleRequest(
        @Schema(description = "이메일 예시", example = "test@test.com")
        String email,
        @Schema(description = "이름 예시", example = "test_name")
        String name,
        @Schema(description = "비밀번호 예시", example = "test_password")
        String password
) {
}