package com.omar.barbers.DTOS;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PlanCreateDTO(

    @NotBlank
    String nombrePlan,

    @NotNull @Positive
    Byte sucursalesMaximo,

    @NotNull @Positive
    Byte barberosMaximo,

    @NotNull @Positive
    Byte adminsMaximo,

    @NotNull @Positive
    Short smsMaximo,

    @NotNull @Positive
    BigDecimal costoSmsExtra

) {}
