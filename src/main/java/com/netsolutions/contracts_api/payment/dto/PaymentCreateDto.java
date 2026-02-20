package com.netsolutions.contracts_api.payment.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;
import java.time.LocalDate;

@Data
public class PaymentCreateDto {
    @NotNull(message = "El monto es obligatorio")
    @Min(value = 0, message = "El monto no puede ser negativo") // ¡Vital!
    private Double monto;

    @NotNull(message = "La fecha es obligatoria")
    @PastOrPresent(message = "La fecha de pago no puede ser en el futuro")
    private LocalDate fechaPago;

    @NotNull(message = "La forma de pago es obligatoria")
    private String formaPago;

    @NotNull(message = "El ID del contrato es obligatorio")
    private Long contractId;
}