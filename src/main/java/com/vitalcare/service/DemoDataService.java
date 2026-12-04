package com.vitalcare.service;

import com.vitalcare.entity.*;
import com.vitalcare.repository.*;
import java.time.Clock;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Seeds SAMPLE data so a brand-new account is not empty. Every row is flagged demo=true and the UI labels it
 * as sample data; none of it is a real medical reading.
 */
@Service
public class DemoDataService {
    private final HealthReadingRepository readings;
    private final AppointmentRepository appointments;
    private final MedicineReminderRepository reminders;
    private final ReminderHistoryRepository history;
    private final DoctorRepository doctors;
    private final Clock clock;

    public DemoDataService(HealthReadingRepository readings, AppointmentRepository appointments,
                           MedicineReminderRepository reminders, ReminderHistoryRepository history,
                           DoctorRepository doctors, Clock clock) {
        this.readings = readings;
        this.appointments = appointments;
        this.reminders = reminders;
        this.history = history;
        this.doctors = doctors;
        this.clock = clock;
    }

    @Transactional
    public void seed(PatientProfile p) {
        LocalDateTime now = LocalDateTime.now(clock);

        reading(p, ReadingType.HEART_RATE, "72", "bpm", now);
        reading(p, ReadingType.BLOOD_PRESSURE, "120/80", "mmHg", now);
        reading(p, ReadingType.BLOOD_SUGAR, "98", "mg/dL", now);
        reading(p, ReadingType.TEMPERATURE, "98.6", "°F", now);

        Map<String, Doctor> byName = doctors.findAll().stream()
                .collect(Collectors.toMap(Doctor::getName, Function.identity(), (a, b) -> a));
        LocalDateTime threePm = now.toLocalDate().atTime(15, 0);
        if (!threePm.isAfter(now)) {
            threePm = threePm.plusDays(1);
        }
        appointment(p, byName.get("Dr. Sneha Kapoor"), threePm, AppointmentStatus.CONFIRMED);
        appointment(p, byName.get("Dr. Rajiv Mehta"), now.toLocalDate().plusDays(1).atTime(11, 0),
                AppointmentStatus.PENDING);

        MedicineReminder metformin = reminder(p, "Metformin 500mg", "Twice daily", "08:00", "After breakfast");
        reminder(p, "Amlodipine 5mg", "Once daily", "14:00", "After lunch");
        reminder(p, "Atorvastatin 10mg", "Once daily", "21:00", "After dinner");

        ReminderHistory taken = new ReminderHistory();
        taken.setReminder(metformin);
        taken.setScheduledDate(now.toLocalDate());
        taken.setScheduledTime(LocalTime.of(8, 0));
        taken.setStatus(DoseStatus.TAKEN);
        history.save(taken);
    }

    private void reading(PatientProfile p, ReadingType type, String value, String unit, LocalDateTime at) {
        HealthReading r = new HealthReading();
        r.setPatient(p);
        r.setType(type);
        r.setValueText(value);
        r.setUnit(unit);
        r.setStatus("Normal");
        r.setRecordedAt(at);
        r.setDemo(true);
        readings.save(r);
    }

    private void appointment(PatientProfile p, Doctor d, LocalDateTime when, AppointmentStatus status) {
        if (d == null) return;
        Appointment a = new Appointment();
        a.setPatient(p);
        a.setDoctor(d);
        a.setAppointmentTime(when);
        a.setStatus(status);
        a.setDemo(true);
        appointments.save(a);
    }

    private MedicineReminder reminder(PatientProfile p, String name, String freq, String times, String meal) {
        MedicineReminder r = new MedicineReminder();
        r.setPatient(p);
        r.setMedicineName(name);
        r.setDosage("1 tablet");
        r.setFrequency(freq);
        r.setTimesCsv(times);
        r.setMealInstruction(meal);
        r.setEnabled(true);
        r.setDemo(true);
        return reminders.save(r);
    }
}
