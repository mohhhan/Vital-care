package com.vitalcare.repository;

import com.vitalcare.entity.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
    long countByPatientId(Long patientId);
}
