package com.vitalcare.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "reminder_history",
       uniqueConstraints = @UniqueConstraint(name = "uk_dose", columnNames = {"reminder_id", "scheduledDate", "scheduledTime"}))
@Getter @Setter @NoArgsConstructor
public class ReminderHistory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "reminder_id", nullable = false)
    private MedicineReminder reminder;

    @Column(nullable = false) private LocalDate scheduledDate;
    @Column(nullable = false) private LocalTime scheduledTime;

    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 10)
    private DoseStatus status = DoseStatus.PENDING;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
