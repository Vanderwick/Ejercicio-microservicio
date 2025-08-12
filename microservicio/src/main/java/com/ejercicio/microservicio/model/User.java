package com.ejercicio.microservicio.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
    description = "Entidad principal que representa a un usuario en el sistema",
    requiredProperties = {
        "id", "nombre", "correo", "fechaNacimiento", 
        "direccionPrincipal", "metodosPago", "preferencias"
    }
)
@Data
public class User {
    @Schema(
        description = "Id del usuario",
        example = "USR-001",
        minLength = 7,
        maxLength = 10,
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Id obligatorio")
    private String id;
    
    @Schema(
        description = "Nombre completo del usuario",
        example = "Juan Pérez",
        minLength = 2,
        maxLength = 100,
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Nombre obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    private String nombre;
    
    @Schema(
        description = "Dirección de correo electrónico válida",
        example = "juan.perez@example.com",
        format = "email",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Correo obligatorio")
    @Email(message = "El correo debe tener un formato válido: ejemplo@email.com")
    private String correo;
    
    @Schema(
        description = "Fecha de nacimiento del usuario en formato YYYY-MM-DD",
        example = "1990-05-15",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "Fecha de nacimiento debe ser en el pasado")
    @Past(message = "La fecha debe ser anterior a la fecha actual")
    private LocalDate fechaNacimiento;
    
    @Schema(
        description = "Indica si el usuario está activo en el sistema",
        example = "true",
        defaultValue = "true"
    )
    private boolean activo;
    
    @Schema(
        description = "Dirección principal del usuario",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "Dirección principal obligatoria")
    @Valid
    private Addresses direccionPrincipal;
    
    @Schema(
        description = "Lista de direcciones alternativas del usuario",
        nullable = true
    )
    @Valid
    private List<Addresses> direccionesAlternas;
    
    @Schema(
        description = "Métodos de pago asociados al usuario (mínimo 1 requerido)",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotEmpty(message = "Al menos un método de pago requerido")
    @Valid
    private List<PaymentMethod> metodosPago;
    
    @Schema(
        description = "Preferencias de configuración del usuario",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "Indique sus preferencias")
    @Valid
    private Preferences preferencias;
}
