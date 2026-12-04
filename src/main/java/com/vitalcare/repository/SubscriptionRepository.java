package com.vitalcare.repository;

import com.vitalcare.entity.Subscription;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    Optional<Subscription> findFirstByPatientIdAndStatus(Long patientId, String status);
}
