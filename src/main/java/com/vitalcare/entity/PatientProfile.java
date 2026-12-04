package com.vitalcare.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "patient_profiles")
@Getter @Setter @NoArgsConstructor
public class PatientProfile {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false, length = 120)
    private String fullName;
    private Integer age;
    @Column(length = 20)
    private String gender;
    @Column(length = 5)
    private String bloodGroup;
    @Column(length = 20)
    private String mobile;

    @OneToMany(mappedBy = "profile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MedicalCondition> conditions = new ArrayList<>();

    @CreationTimestamp @Column(updatable = false)
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public void addCondition(String name) {
        MedicalCondition c = new MedicalCondition();
        c.setProfile(this);
        c.setName(name);
        conditions.add(c);
    }
}
