package com.ejercicio.microservicio.model;

import jakarta.validation.constraints.*;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
    description = "Método de pago asociado a un usuario",
    requiredProperties = {"tipo", "isValidPaymentMethod"},
    discriminatorProperty = "tipo"
)
@Data
public class PaymentMethod {
    @Schema(
        description = "Tipo de método de pago",
        requiredMode = Schema.RequiredMode.REQUIRED,
        implementation = Tipo.class
    )
    public enum Tipo { 
        @Schema(name = "TARJETA_CREDITO", description = "Tarjeta de crédito/débito") 
        TARJETA_CREDITO, 
        
        @Schema(name = "PAYPAL", description = "Cuenta de PayPal") 
        PAYPAL 
    }
    
    @Schema(
        description = "Tipo de método de pago",
        requiredMode = Schema.RequiredMode.REQUIRED,
        example = "TARJETA_CREDITO"
    )
    @NotNull(message = "Introduzca un metodo de pago valido")
    private Tipo tipo;
    
    @Schema(
        description = "Número de tarjeta enmascarado (solo para tipo TARJETA_CREDITO)",
        example = "**** **** **** 1234",
        pattern = "^\\*{4}\\s\\*{4}\\s\\*{4}\\s\\d{4}$"
    )
    private String numeroEnmascarado;
    
    @Schema(
        description = "Fecha de expiración en formato MM/YY (solo para tipo TARJETA_CREDITO)",
        example = "12/25",
        pattern = "^(0[1-9]|1[0-2])/[0-9]{2}$"
    )
    private String fechaExpiracion;
    
    @Schema(
        description = "Email asociado a la cuenta PayPal (solo para tipo PAYPAL)",
        example = "usuario@paypal.com",
        format = "email"
    )
    @Email(message = "El email de PayPal debe ser válido: ejemplo@email.com")
    private String email;
    
    @Schema(
        description = "Indica si los datos del método de pago son válidos para el tipo seleccionado",
        accessMode = Schema.AccessMode.READ_ONLY,
        hidden = true
    )
    @AssertTrue(message = "Los datos del método de pago no son válidos para el tipo seleccionado")
    private boolean isValidPaymentMethod() {
        if (tipo == null) return false;
        
        if (tipo == Tipo.TARJETA_CREDITO) {
            return numeroEnmascarado != null && !numeroEnmascarado.isBlank() &&
                   fechaExpiracion != null && !fechaExpiracion.isBlank();
        } else if (tipo == Tipo.PAYPAL) {
            return email != null && !email.isBlank();
        }
        return false;
    }
}