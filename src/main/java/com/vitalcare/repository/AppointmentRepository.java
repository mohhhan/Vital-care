package com.vitalcare.repository;

import com.vitalcare.entity.Appointment;
import com.vitalcare.entity.AppointmentStatus;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    @Query("""
           select a from Appointment a join fetch a.doctor
           where a.patient.id = :patientId and a.appointmentTime >= :from and a.status in :statuses
           order by a.appointmentTime asc
           """)
    List<Appointment> findUpcoming(@Param("patientId") Long patientId,
                                   @Param("from") LocalDateTime from,
                                   @Param("statuses") Collection<AppointmentStatus> statuses);
}
