package com.kodaticketing.koda_ticket.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

// import jakarta.validation.constraints.Positive;
// import lombok.Data;

public record TicketRequest(
    @NotBlank
    @Size(max = 120, message = "Ticket even max 120 karakter")
    String evenName,

    @NotNull 
    @DecimalMin(value = "0.01", message = "Price harus > 1")
    @Digits(integer = 12, fraction = 2, message = "Invalid pressision price")
    BigDecimal price,

    @NotNull
    @PositiveOrZero
    @Max(value = 1_000_000)
    int availableStock
){}
