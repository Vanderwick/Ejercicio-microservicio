package com.ejercicio.microservicio.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
    description = "Preferencias de configuración del usuario",
    requiredProperties = {"idioma", "zonaHoraria", "notificaciones"}
)
@Data
public class Preferences {
    @Schema(
        description = "Idioma",
        example = "es",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Idioma obligatorio")
    private String idioma;
    
    @Schema(
        description = "Zona horaria preferida",
        example = "Mexico",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "La zona horaria es obligatoria")
    private String zonaHoraria;
    
    @Schema(
        description = "Configuraciones de notificación del usuario",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "Las configuraciones de notificación son obligatorias")
    @Valid
    private Notifications notificaciones;
}