package com.ejercicio.microservicio.model;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
    description = "Configuración de preferencias de notificación del usuario"
)
@Data
public class Notifications {
    @Schema(
        description = "Indica si el usuario acepta notificaciones por email",
        example = "true",
        defaultValue = "false"
    )
    private boolean email;
    
    @Schema(
        description = "Indica si el usuario acepta notificaciones por SMS",
        example = "false",
        defaultValue = "false"
    )
    private boolean sms;
    
    @Schema(
        description = "Indica si el usuario acepta notificaciones push",
        example = "true",
        defaultValue = "false"
    )
    private boolean push;
}