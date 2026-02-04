package com.omar.barbers.entities;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "barberias")
@Getter
@Setter
@NoArgsConstructor
public class barberia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name =  "id_barberia")
    private Long idBarberia;

    @Column(name = "nombre_barberia", nullable = false)
    private String nombreBarberia;

    @Column(name = "subdominio", nullable = false)
    private String subdominio;

    @Column(name = "color_principal",nullable = false)
    private String colorPrincipal;

    @Column(name = "color_secundario",nullable = false)
    private String colorSecundario;

    @Column(name = "color_texto",nullable = false)
    private String colorTexto;

    @Column(name = "logo_url",nullable = false)
    private String logoUrl;

    @Column(name = "estado_pago",nullable = false)
    private Byte estadoPago;

    @Column(name = "fecha_vencimiento",nullable = false)
    private LocalDateTime fechaVencimiento;

    @Column(name = "instagram_url")
    private String instagram;

    @Column(name = "facebook_url")
    private String facebook;

    @Column(name = "tiktok_url")
    private String tiktok;

    @Column(name = "whatsapp_url")
    private String whatsappUrl;

    @Column(name = "telefono_whatsapp")
    private String telefonoWhatsapp;

    @Column(name = "telefono_llamadas")
    private String telefonoLlamadas;

    @ManyToOne
    @JoinColumn(name = "id_plan")
    @Column(nullable = false)
    private Plan plan;

    @Column(name = "pago_mensual", nullable = false)
    private Integer pagoMensual;

    @Column(name = "pago_efectivo", nullable = false)
    private Boolean pagoEfectivo;

    @Column(name = "pago_tarjeta", nullable = false)
    private Boolean pagoTarjeta;

    @Column(name = "pago_transferencia", nullable = false)
    private Boolean pagoTransferencia;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    private void prePersist(){
        this.idBarberia = null;
        this.createdAt = LocalDateTime.now(ZoneOffset.UTC);
    }

    @PreUpdate
    private void preUpdate(){
        this.updatedAt = LocalDateTime.now(ZoneOffset.UTC);
    }
}
