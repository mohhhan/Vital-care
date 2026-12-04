package com.vitalcare.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

/** Table is named "orders" (ORDER is a reserved SQL word, so the class is CustomerOrder). */
@Entity
@Table(name = "orders", uniqueConstraints = @UniqueConstraint(name = "uk_order_code", columnNames = "orderCode"),
       indexes = @Index(name = "idx_order_patient", columnList = "patient_id"))
@Getter @Setter @NoArgsConstructor
public class CustomerOrder {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 24) private String orderCode;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private PatientProfile patient;

    @Column(nullable = false, precision = 10, scale = 2) private BigDecimal subtotal;
    @Column(nullable = false, precision = 10, scale = 2) private BigDecimal discount;
    @Column(nullable = false, precision = 10, scale = 2) private BigDecimal deliveryFee;
    @Column(nullable = false, precision = 10, scale = 2) private BigDecimal total;
    @Column(nullable = false, length = 20) private String status = "PLACED";

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    @CreationTimestamp @Column(updatable = false)
    private LocalDateTime createdAt;
}
