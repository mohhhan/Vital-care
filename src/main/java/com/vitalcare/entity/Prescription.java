package com.vitalcare.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "prescriptions", uniqueConstraints = {
    @UniqueConstraint(name = "uk_rx_code", columnNames = "code"),
    @UniqueConstraint(name = "uk_rx_token", columnNames = "accessToken")})
@Getter @Setter @NoArgsConstructor
public class Prescription {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Human-readable unique prescription ID, e.g. RX-20261204-A1B2C3. */
    @Column(nullable = false, length = 32)
    private String code;

    /** Unguessable random token encoded in the QR code. Scanning still requires login + ownership. */
    @Column(nullable = false, length = 64)
    private String accessToken;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private PatientProfile patient;

    @Column(nullable = false, length = 120) private String patientName;
    @Column(nullable = false, length = 120) private String doctorName;
    @Column(nullable = false, length = 255) private String diagnosis;
    @Column(length = 1000) private String notes;
    @Column(nullable = false) private LocalDate prescriptionDate;
    private boolean demo;

    @OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PrescriptionMedicine> medicines = new ArrayList<>();

    @CreationTimestamp @Column(updatable = false)
    private LocalDateTime createdAt;
}
