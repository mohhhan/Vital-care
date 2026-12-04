package com.vitalcare.service;

import com.vitalcare.dto.DashboardView;
import com.vitalcare.entity.*;
import com.vitalcare.exception.ResourceNotFoundException;
import com.vitalcare.repository.*;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DashboardService {
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH);
    private static final DateTimeFormatter DATE_TIME = DateTimeFormatter.ofPattern("d MMM, h:mm a", Locale.ENGLISH);

    private final CurrentPatientService current;
    private final PatientProfileRepository profiles;
    private final HealthReadingRepository readings;
    private final AppointmentRepository appointments;
    private final MedicineReminderRepository reminders;
    private final ReminderHistoryRepository history;
    private final Clock clock;

    public DashboardService(CurrentPatientService current, PatientProfileRepository profiles,
                            HealthReadingRepository readings, AppointmentRepository appointments,
                            MedicineReminderRepository reminders, ReminderHistoryRepository history, Clock clock) {
        this.current = current;
        this.profiles = profiles;
        this.readings = readings;
        this.appointments = appointments;
        this.reminders = reminders;
        this.history = history;
        this.clock = clock;
    }

    @Transactional(readOnly = true)
    public DashboardView build() {
        Long patientId = current.requireId();
        PatientProfile p = profiles.findById(patientId).orElseThrow(() -> new ResourceNotFoundException("Profile"));
        LocalDateTime now = LocalDateTime.now(clock);

        String first = p.getFullName().trim().split("\\s+")[0];
        List<DashboardView.Stat> stats = new ArrayList<>();
        boolean anyDemo = false;
        for (ReadingType type : ReadingType.values()) {
            Optional<HealthReading> r = readings.findFirstByPatientIdAndTypeOrderByRecordedAtDesc(patientId, type);
            String[] meta = statMeta(type);
            if (r.isPresent()) {
                anyDemo |= r.get().isDemo();
                stats.add(new DashboardView.Stat(meta[0], meta[1], r.get().getValueText(), r.get().getUnit(),
                        r.get().getStatus(), r.get().isDemo()));
            } else {
                stats.add(new DashboardView.Stat(meta[0], meta[1], "—", "", "No data", false));
            }
        }

        List<DashboardView.Appt> appts = appointments.findUpcoming(patientId, now,
                List.of(AppointmentStatus.PENDING, AppointmentStatus.CONFIRMED)).stream()
                .limit(5)
                .map(a -> new DashboardView.Appt(a.getId(), avatarOf(a.getDoctor().getName()),
                        a.getDoctor().getName(), a.getDoctor().getSpecialization(),
                        whenLabel(a.getAppointmentTime(), now.toLocalDate()),
                        capitalize(a.getStatus().name()), a.isDemo()))
                .toList();

        LocalDate today = now.toLocalDate();
        Map<String, DoseStatus> statusByDose = new HashMap<>();
        for (ReminderHistory h : history.findByReminderPatientIdAndScheduledDate(patientId, today)) {
            statusByDose.put(h.getReminder().getId() + "@" + h.getScheduledTime(), h.getStatus());
        }
        List<DashboardView.Dose> doses = new ArrayList<>();
        for (MedicineReminder r : reminders.findByPatientIdAndEnabledTrueOrderByIdAsc(patientId)) {
            for (String t : r.getTimesCsv().split(",")) {
                LocalTime time = LocalTime.parse(t.trim());
                DoseStatus s = statusByDose.getOrDefault(r.getId() + "@" + time, DoseStatus.PENDING);
                String instruction = (r.getMealInstruction() == null ? "Anytime" : r.getMealInstruction())
                        + (r.getDosage() == null || r.getDosage().isBlank() ? "" : " · " + r.getDosage());
                doses.add(new DashboardView.Dose(r.getId(), time, time.format(TIME).toUpperCase(Locale.ENGLISH),
                        r.getMedicineName(), instruction, s.name()));
            }
        }
        doses.sort(Comparator.comparing(DashboardView.Dose::time));

        List<String> conditions = p.getConditions().stream().map(MedicalCondition::getName).sorted().toList();
        return new DashboardView(greeting(now.toLocalTime()), first, first.substring(0, 1).toUpperCase(),
                stats, appts, doses, conditions, anyDemo);
    }

    private static String[] statMeta(ReadingType t) {
        return switch (t) {
            case HEART_RATE -> new String[]{"❤️", "Heart Rate"};
            case BLOOD_PRESSURE -> new String[]{"🩺", "Blood Pressure"};
            case BLOOD_SUGAR -> new String[]{"🩸", "Blood Sugar"};
            case TEMPERATURE -> new String[]{"🌡️", "Temperature"};
        };
    }

    static String greeting(LocalTime t) {
        if (t.isBefore(LocalTime.NOON)) return "Good Morning";
        if (t.isBefore(LocalTime.of(17, 0))) return "Good Afternoon";
        return "Good Evening";
    }

    static String avatarOf(String doctorName) {
        String n = doctorName.replaceFirst("^Dr\\.?\\s*", "");
        return "Dr." + (n.isEmpty() ? "" : n.substring(0, 1).toUpperCase());
    }

    private static String whenLabel(LocalDateTime t, LocalDate today) {
        if (t.toLocalDate().equals(today)) return "Today, " + t.format(TIME);
        if (t.toLocalDate().equals(today.plusDays(1))) return "Tomorrow, " + t.format(TIME);
        return t.format(DATE_TIME);
    }

    private static String capitalize(String s) {
        return s.charAt(0) + s.substring(1).toLowerCase();
    }
}
