package com.vitalcare.repository;

import com.vitalcare.entity.MedicineReminder;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicineReminderRepository extends JpaRepository<MedicineReminder, Long> {
    List<MedicineReminder> findByPatientIdAndEnabledTrueOrderByIdAsc(Long patientId);
    List<MedicineReminder> findByPatientIdOrderByIdDesc(Long patientId);
    /** Ownership-safe lookup: never fetch a reminder by id alone. */
    Optional<MedicineReminder> findByIdAndPatientId(Long id, Long patientId);
    List<MedicineReminder> findByEnabledTrue();
}
