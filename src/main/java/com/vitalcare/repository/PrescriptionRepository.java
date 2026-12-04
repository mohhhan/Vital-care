package com.vitalcare.repository;

import com.vitalcare.entity.Prescription;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
    List<Prescription> findByPatientIdOrderByPrescriptionDateDescIdDesc(Long patientId);
    Optional<Prescription> findByIdAndPatientId(Long id, Long patientId);
    Optional<Prescription> findByAccessTokenAndPatientId(String token, Long patientId);
    long countByPatientId(Long patientId);
}
