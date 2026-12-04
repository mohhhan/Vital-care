package com.vitalcare.dto;

import java.time.LocalTime;
import java.util.List;

/** Read-only view model for the dashboard. Thymeleaf calls the record accessors explicitly, e.g. view.stats(). */
public record DashboardView(
        String greeting,
        String name,
        String initial,
        List<Stat> stats,
        List<Appt> appointments,
        List<Dose> doses,
        List<String> conditions,
        boolean hasDemoData) {

    public record Stat(String icon, String label, String value, String unit, String status, boolean demo) {}

    public record Appt(Long id, String avatar, String doctorName, String specialization, String when,
                       String status, boolean demo) {}

    public record Dose(Long reminderId, LocalTime time, String timeLabel, String medicine,
                       String instruction, String status) {}
}
