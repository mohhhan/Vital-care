package com.vitalcare.repository;

import com.vitalcare.entity.HealthReading;
import com.vitalcare.entity.ReadingType;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HealthReadingRepository extends JpaRepository<HealthReading, Long> {
    Optional<HealthReading> findFirstByPatientIdAndTypeOrderByRecordedAtDesc(Long patientId, ReadingType type);
}
