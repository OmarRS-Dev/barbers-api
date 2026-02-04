package com.omar.barbers.DTOS;

import java.math.BigDecimal;

@SuppressWarnings("unused")
public record PlanResponseDTO(
    Byte idPlan,
    String nombrePlan,
    Byte sucursalesMaximo,
    Byte barberosMaximo,
    Byte adminsMaximo,
    Short smsMaximo,
    BigDecimal costoSmsExtra
){}
