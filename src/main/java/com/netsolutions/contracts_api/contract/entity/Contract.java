package com.netsolutions.contracts_api.contract.entity;

import com.netsolutions.contracts_api.contract.enums.ContractStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "contratos")
public class Contract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String identificador; // Ejemplo: "CTR-2026-001"

    @Column(nullable = false)
    private LocalDate fechaInicio;

    @Column(nullable = false)
    private LocalDate fechaFin;

    @Column(nullable = false)
    private BigDecimal montoMensual;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ContractStatus estado;

    @Column(name = "client_id", nullable = false)
    private Long clientId;
}