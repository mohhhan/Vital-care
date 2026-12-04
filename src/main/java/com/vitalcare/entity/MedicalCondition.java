package com.vitalcare.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "medical_conditions",
       uniqueConstraints = @UniqueConstraint(name = "uk_condition_profile_name", columnNames = {"profile_id", "name"}))
@Getter @Setter @NoArgsConstructor
public class MedicalCondition {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "profile_id", nullable = false)
    private PatientProfile profile;

    @Column(nullable = false, length = 80)
    private String name;
}
