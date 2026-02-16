package com.yieldtrack.model;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "assets")
public class FixedIncomeAsset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String assetName; // e.g., "Government Bond 2026"

    private BigDecimal interestRate; // e.g., 7.5%
    
    private LocalDate maturityDate;
    
    // TODO: Add Logic for Lock-in period validation
}