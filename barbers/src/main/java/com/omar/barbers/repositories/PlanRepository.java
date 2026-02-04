package com.omar.barbers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.omar.barbers.entities.Plan;

@Repository
public interface PlanRepository extends JpaRepository<Plan, Byte> {

}
