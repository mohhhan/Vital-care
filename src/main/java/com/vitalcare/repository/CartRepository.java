package com.vitalcare.repository;

import com.vitalcare.entity.Cart;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByPatientId(Long patientId);
}
