package com.vitalcare.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "health_readings", indexes = {
    @Index(name = "idx_reading_patient_type", columnList = "patient_id, type, recordedAt")})
@Getter @Setter @NoArgsConstructor
public class HealthReading {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private PatientProfile patient;

    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 20)
    private ReadingType type;

    @Column(nullable = false, length = 20)
    private String valueText;
    @Column(length = 16)
    private String unit;
    @Column(length = 24)
    private String status;
    private LocalDateTime recordedAt;

    /** Demonstration values are never real medical readings and are labelled as such in the UI. */
    private boolean demo;
}
