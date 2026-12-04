package com.vitalcare.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "medicine_reminders", indexes = @Index(name = "idx_reminder_patient", columnList = "patient_id"))
@Getter @Setter @NoArgsConstructor
public class MedicineReminder {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private PatientProfile patient;

    @Column(nullable = false, length = 120) private String medicineName;
    @Column(length = 60) private String dosage;
    /** Once daily / Twice daily / Thrice daily / Weekly */
    @Column(nullable = false, length = 30) private String frequency;
    /** Comma separated HH:mm values, e.g. "08:00,21:00". */
    @Column(nullable = false, length = 100) private String timesCsv;
    /** After breakfast / Before breakfast / After lunch / After dinner / Anytime */
    @Column(length = 40) private String mealInstruction;
    /** null = ongoing */
    private Integer durationDays;
    private boolean enabled = true;
    private boolean demo;

    @CreationTimestamp @Column(updatable = false)
    private LocalDateTime createdAt;
}
