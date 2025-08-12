package com.ejercicio.microservicio.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
    description = "Representa una dirección postal física",
    requiredProperties = {"calle", "numero", "ciudad", "pais", "codigoPostal"}
)
@Data
public class Addresses {
    @Schema(
        description = "Nombre de la calle o avenida",
        example = "Av. Reforma",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Calle obligatoria")
    private String calle;
    
    @Schema(
        description = "Número obligatorio, de no tener un número, usar 'S/N'",
        example = "123",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Número obligatorio, de no tener un número, usar 'S/N'")
    private String numero;
    
    @Schema(
        description = "Ciudad o localidad",
        example = "Ciudad de México",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Ciudad obligatoria")
    private String ciudad;
    
    @Schema(
        description = "País",
        example = "México",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "País obligatorio")
    private String pais;
    
    @Schema(
        description = "Código postal",
        example = "01000",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Código postal obligatorio")
    private String codigoPostal;
}