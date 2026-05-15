package com.titrisation.benchmark.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OperationTitrisation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private String pays;

    private String type; // Equity or Debt

    private Double montant;

    private LocalDate dateEmission;

    private String secteur;
}