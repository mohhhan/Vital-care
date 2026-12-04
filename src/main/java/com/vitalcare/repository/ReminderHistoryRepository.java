package com.vitalcare.repository;

import com.vitalcare.entity.ReminderHistory;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReminderHistoryRepository extends JpaRepository<ReminderHistory, Long> {
    List<ReminderHistory> findByReminderPatientIdAndScheduledDate(Long patientId, LocalDate date);
}
