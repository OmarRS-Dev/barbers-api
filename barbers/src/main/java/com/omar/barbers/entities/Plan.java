package com.omar.barbers.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "planes")
@Getter
@Setter
@NoArgsConstructor
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_plan")
    private Byte idPlan;

    @Column(name = "nombre_plan", nullable = false)
    private String nombrePlan;

    @Column(name = "sucursales_maximo", nullable = false)
    private Byte  sucursalesMaximo;

    @Column(name = "barberos_maximo", nullable = false)
    private Byte  barberosMaximo;

    @Column(name = "admins_maximo", nullable = false)
    private Byte  adminsMaximo;

    @Column(name = "sms_maximo", nullable = false)
    private Short smsMaximo;

    @Column(name = "costo_sms_extra", nullable = false)
    private BigDecimal costoSmsExtra;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    private void prePersist(){
        this.idPlan = null;
        this.createdAt = LocalDateTime.now(ZoneOffset.UTC);
        this.updatedAt = LocalDateTime.now(ZoneOffset.UTC);
    }

    @PreUpdate
    private void preUpdate(){
        this.updatedAt = LocalDateTime.now(ZoneOffset.UTC);
    }
}
