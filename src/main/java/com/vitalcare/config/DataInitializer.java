package com.vitalcare.config;

import com.vitalcare.dto.RegistrationForm;
import com.vitalcare.entity.Doctor;
import com.vitalcare.entity.Medicine;
import com.vitalcare.repository.DoctorRepository;
import com.vitalcare.repository.MedicineRepository;
import com.vitalcare.repository.UserRepository;
import com.vitalcare.service.RegistrationService;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/** Loads the reference site's catalogue (doctors, medicines) once, and optionally a local demo account. */
@Component
public class DataInitializer implements CommandLineRunner {
    private final DoctorRepository doctors;
    private final MedicineRepository medicines;
    private final UserRepository users;
    private final RegistrationService registration;
    private final boolean demoUser;

    public DataInitializer(DoctorRepository doctors, MedicineRepository medicines, UserRepository users,
                           RegistrationService registration,
                           @Value("${vitalcare.demo-user.enabled:false}") boolean demoUser) {
        this.doctors = doctors;
        this.medicines = medicines;
        this.users = users;
        this.registration = registration;
        this.demoUser = demoUser;
    }

    @Override
    public void run(String... args) {
        if (doctors.count() == 0) {
            doctors.saveAll(List.of(
                doctor("Dr. Sneha Kapoor", "Cardiologist", 12, "4.9", true, "👩‍⚕️"),
                doctor("Dr. Rajiv Mehta", "Diabetologist", 9, "4.7", true, "👨‍⚕️"),
                doctor("Dr. Priya Nair", "General Physician", 7, "4.8", false, "👩‍⚕️"),
                doctor("Dr. Arjun Patel", "Neurologist", 15, "4.6", true, "👨‍⚕️")));
        }
        if (medicines.count() == 0) {
            medicines.saveAll(List.of(
                medicine("Metformin 500mg", "Strip of 15 tablets", "Cipla", "42"),
                medicine("Amlodipine 5mg", "Strip of 10 tablets", "Sun Pharma", "38"),
                medicine("Atorvastatin 10mg", "Strip of 10 tablets", "Dr. Reddy's", "55")));
        }
        if (demoUser && !users.existsByEmailIgnoreCase("demo@vitalcare.local")) {
            RegistrationForm f = new RegistrationForm();
            f.setFullName("Demo Patient");
            f.setAge(45);
            f.setGender("Male");
            f.setBloodGroup("O+");
            f.setMobile("9876543210");
            f.setEmail("demo@vitalcare.local");
            f.setPassword("Demo@1234");
            f.setConditions(List.of("Diabetes", "Blood Pressure"));
            registration.register(f);
        }
    }

    private static Doctor doctor(String name, String spec, int years, String rating, boolean online, String avatar) {
        Doctor d = new Doctor();
        d.setName(name);
        d.setSpecialization(spec);
        d.setExperienceYears(years);
        d.setRating(new BigDecimal(rating));
        d.setOnline(online);
        d.setAvatar(avatar);
        return d;
    }

    private static Medicine medicine(String name, String pack, String maker, String price) {
        Medicine m = new Medicine();
        m.setName(name);
        m.setPackSize(pack);
        m.setManufacturer(maker);
        m.setPrice(new BigDecimal(price));
        return m;
    }
}
