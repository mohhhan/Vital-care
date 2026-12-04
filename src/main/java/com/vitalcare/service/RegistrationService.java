package com.vitalcare.service;

import com.vitalcare.dto.RegistrationForm;
import com.vitalcare.entity.PatientProfile;
import com.vitalcare.entity.User;
import com.vitalcare.exception.DuplicateEmailException;
import com.vitalcare.repository.UserRepository;
import java.util.List;
import java.util.Set;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrationService {
    public static final List<String> CONDITION_OPTIONS = List.of("Diabetes", "Blood Pressure", "Thyroid", "Heart");

    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final DemoDataService demoData;
    private final boolean demoEnabled;

    public RegistrationService(UserRepository users, PasswordEncoder encoder, DemoDataService demoData,
                               @Value("${vitalcare.demo-data.enabled:false}") boolean demoEnabled) {
        this.users = users;
        this.encoder = encoder;
        this.demoData = demoData;
        this.demoEnabled = demoEnabled;
    }

    @Transactional
    public void register(RegistrationForm form) {
        String email = form.getEmail().trim().toLowerCase();
        if (users.existsByEmailIgnoreCase(email)) {
            throw new DuplicateEmailException(email);
        }
        User user = new User();
        user.setEmail(email);
        user.setPasswordHash(encoder.encode(form.getPassword()));

        PatientProfile profile = new PatientProfile();
        profile.setUser(user);
        profile.setFullName(form.getFullName().trim());
        profile.setAge(form.getAge());
        profile.setGender(form.getGender());
        profile.setBloodGroup(form.getBloodGroup());
        profile.setMobile(form.getMobile().trim());
        Set.copyOf(form.getConditions() == null ? List.of() : form.getConditions()).stream()
                .filter(CONDITION_OPTIONS::contains)
                .sorted()
                .forEach(profile::addCondition);
        user.setProfile(profile);

        users.save(user);   // cascades to the profile and its conditions
        if (demoEnabled) {
            demoData.seed(profile);
        }
    }
}
