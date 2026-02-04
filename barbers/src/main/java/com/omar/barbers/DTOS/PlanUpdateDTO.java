package com.omar.barbers.DTOS;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record PlanUpdateDTO(


    @NotBlank
    String nombrePlan,

    @Positive
    Byte sucursalesMaximo,
    
    @Positive
    Byte barberosMaximo,
    
    @Positive
    Byte adminsMaximo,
    
    @Positive
    Short smsMaximo,
    
    @Positive
    BigDecimal costoSmsExtra
) {}
