package com.omar.barbers.services;

import java.util.List;

import com.omar.barbers.DTOS.PlanCreateDTO;
import com.omar.barbers.DTOS.PlanResponseDTO;
import com.omar.barbers.DTOS.PlanUpdateDTO;

public interface PlanService {
    PlanResponseDTO guardarPlan(PlanCreateDTO dto);
    PlanResponseDTO obtenerPorId(Byte id);
    List<PlanResponseDTO> obtenerTodos();
    PlanResponseDTO actualizarPlan(Byte id, PlanUpdateDTO dto);
    void eliminarPlan (Byte id);    
}
