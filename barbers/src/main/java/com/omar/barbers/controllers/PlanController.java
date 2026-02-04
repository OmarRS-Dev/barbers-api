package com.omar.barbers.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.omar.barbers.DTOS.PlanCreateDTO;
import com.omar.barbers.DTOS.PlanResponseDTO;
import com.omar.barbers.DTOS.PlanUpdateDTO;
import com.omar.barbers.services.PlanService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/api/v1/planes")
public class PlanController {

    private final PlanService planService;
    
    
    public PlanController(PlanService planService) {
        this.planService = planService;
    }

    //Guardar plan
    @PostMapping
    public ResponseEntity<PlanResponseDTO> guardarPlan(
        @Valid @RequestBody PlanCreateDTO plan){
        PlanResponseDTO respuesta = planService.guardarPlan(plan);
        return ResponseEntity.ok(respuesta);
    }

    //Editar plan
    @PutMapping("/{id}")
    public ResponseEntity<PlanResponseDTO> actualizarPlan(
        @PathVariable Byte id,
        @RequestBody  @Valid PlanUpdateDTO dto){
        PlanResponseDTO respuesta = planService.actualizarPlan(id, dto);
        return ResponseEntity.ok(respuesta);
    }

    //Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<PlanResponseDTO> obtenerPorId(
        @PathVariable Byte id){
        PlanResponseDTO respuesta = planService.obtenerPorId(id);
        return ResponseEntity.ok(respuesta);
    }

    //Listar todos
    @GetMapping
    public ResponseEntity<List<PlanResponseDTO>> listarTodos(){
        return ResponseEntity.ok(planService.obtenerTodos());
    }
    
    //Borrar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPlan (
        @PathVariable Byte id){
        planService.eliminarPlan(id);
        return ResponseEntity.noContent().build();
    }
}
