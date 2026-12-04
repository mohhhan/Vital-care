package com.vitalcare.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "medicines", uniqueConstraints = @UniqueConstraint(name = "uk_medicine_name", columnNames = "name"))
@Getter @Setter @NoArgsConstructor
public class Medicine {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 120) private String name;
    @Column(length = 120) private String packSize;
    @Column(length = 120) private String manufacturer;
    @Column(nullable = false, precision = 10, scale = 2) private BigDecimal price;
    private boolean chronic = true;
}
