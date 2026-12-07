package com.kodaticketing.koda_ticket.models;

import java.math.BigDecimal;

import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


@Entity
public record Ticket(
    @Positive(message = "ProductId must be Positive value")
    @Nullable
    long id,

    @NotBlank(message = "EvenName is Required")
    String evenName,

    @NotNull(message = "Price is Required")
    @DecimalMin(value = "10000.00", inclusive = false, message = "Price minumum 10rb")
    @Column(nullable = false)
    BigDecimal price,

    @NotNull(message = "availablestock is Required")
    int availableStock
){}
