package com.omar.barbers.services.impl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.omar.barbers.DTOS.PlanCreateDTO;
import com.omar.barbers.DTOS.PlanResponseDTO;
import com.omar.barbers.DTOS.PlanUpdateDTO;
import com.omar.barbers.entities.Plan;
import com.omar.barbers.repositories.PlanRepository;
import com.omar.barbers.services.PlanService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class PlanServiceImpl implements PlanService {

    private final PlanRepository planRepository;

    public PlanServiceImpl(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    @Override
    public PlanResponseDTO guardarPlan(PlanCreateDTO dto) {
        Plan plan = new Plan();
        plan.setNombrePlan(dto.nombrePlan());
        plan.setSucursalesMaximo(dto.sucursalesMaximo());
        plan.setBarberosMaximo(dto.barberosMaximo());
        plan.setAdminsMaximo(dto.adminsMaximo());
        plan.setSmsMaximo(dto.smsMaximo());
        plan.setCostoSmsExtra(dto.costoSmsExtra());

        Plan guardado = planRepository.save(plan);
        return toResponseDTO(guardado);
    }

    @Override
    public PlanResponseDTO obtenerPorId(Byte id) {
        Plan plan = planRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Plan no encontrado"));

        return toResponseDTO(plan);
    }

    @Override
    public List<PlanResponseDTO> obtenerTodos() {
        return planRepository.findAll()
            .stream()
            .map(this::toResponseDTO)
            .toList();
    }


    @Override
    public PlanResponseDTO actualizarPlan(Byte id, PlanUpdateDTO dto) {

        Plan plan = planRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Plan no encontrado"));

        plan.setNombrePlan(dto.nombrePlan());
        plan.setSucursalesMaximo(dto.sucursalesMaximo());
        plan.setBarberosMaximo(dto.barberosMaximo());
        plan.setAdminsMaximo(dto.adminsMaximo());
        plan.setSmsMaximo(dto.smsMaximo());
        plan.setCostoSmsExtra(dto.costoSmsExtra());

        Plan guardado = planRepository.save(plan);
        return toResponseDTO(guardado);
        
    }

    @Override
    public void eliminarPlan(Byte id) {
        if (!planRepository.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Plan no encontrado"
            );
        }
        planRepository.deleteById(id);
    }


    private PlanResponseDTO toResponseDTO(Plan plan)
    {
        return new PlanResponseDTO(
            plan.getIdPlan(),
            plan.getNombrePlan(),
            plan.getSucursalesMaximo(),
            plan.getBarberosMaximo(),
            plan.getAdminsMaximo(),
            plan.getSmsMaximo(),
            plan.getCostoSmsExtra()
        );
    }
}
