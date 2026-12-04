package com.vitalcare.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "doctors")
@Getter @Setter @NoArgsConstructor
public class Doctor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 120)
    private String name;
    @Column(nullable = false, length = 80)
    private String specialization;
    private int experienceYears;
    @Column(precision = 2, scale = 1)
    private BigDecimal rating;
    /** true = "Online", false = "Busy Schedule" (as on the reference site). */
    private boolean online;
    /** Emoji avatar used by the reference site. */
    @Column(length = 16)
    private String avatar;
}
