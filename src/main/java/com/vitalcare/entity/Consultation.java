package com.vitalcare.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "consultations", uniqueConstraints = @UniqueConstraint(name = "uk_consult_room", columnNames = "roomId"),
       indexes = @Index(name = "idx_consult_patient", columnList = "patient_id"))
@Getter @Setter @NoArgsConstructor
public class Consultation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private PatientProfile patient;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "appointment_id")
    private Appointment appointment;

    @Column(nullable = false, length = 64) private String roomId;
    @Column(nullable = false, length = 16) private String status = "WAITING";
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
}
