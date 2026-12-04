package com.vitalcare.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "subscriptions", indexes = @Index(name = "idx_sub_patient", columnList = "patient_id, status"))
@Getter @Setter @NoArgsConstructor
public class Subscription {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private PatientProfile patient;

    @Column(nullable = false, length = 60) private String plan = "Chronic Care Plan";
    @Column(nullable = false, length = 12) private String status = "ACTIVE";
    private int discountPercent = 20;
    private LocalDate nextRefillDate;
    private LocalDateTime cancelledAt;

    @CreationTimestamp @Column(updatable = false)
    private LocalDateTime createdAt;
}
