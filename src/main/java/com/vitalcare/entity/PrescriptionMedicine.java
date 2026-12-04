package com.vitalcare.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "prescription_medicines")
@Getter @Setter @NoArgsConstructor
public class PrescriptionMedicine {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "prescription_id", nullable = false)
    private Prescription prescription;

    @Column(nullable = false, length = 120) private String name;
    @Column(length = 60) private String dosage;
    @Column(length = 60) private String frequency;
    @Column(length = 255) private String instructions;
}
