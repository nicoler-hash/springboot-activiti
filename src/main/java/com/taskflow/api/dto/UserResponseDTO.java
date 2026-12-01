package com.taskflow.api.dto;

import com.taskflow.api.model.User;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Usuario registrado (nunca incluye la contraseña)")
public record UserResponseDTO(
        @Schema(description = "Identificador único del usuario", example = "1")
        Long id,

        @Schema(description = "Nombre de usuario", example = "nicole")
        String username
) {
    public static UserResponseDTO fromEntity(User user) {
        return new UserResponseDTO(user.getId(), user.getUsername());
    }
}