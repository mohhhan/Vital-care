package com.vitalcare.service;

import com.vitalcare.repository.PatientProfileRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

/**
 * Single source of truth for "who is the patient making this request".
 * Every controller/service derives the patient from the authenticated session, NEVER from a request parameter.
 */
@Service
public class CurrentPatientService {
    private final PatientProfileRepository profiles;

    public CurrentPatientService(PatientProfileRepository profiles) {
        this.profiles = profiles;
    }

    public Long requireId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getPrincipal())) {
            throw new AccessDeniedException("Not authenticated");
        }
        return profiles.findByUserEmailIgnoreCase(auth.getName())
                .orElseThrow(() -> new AccessDeniedException("No patient profile"))
                .getId();
    }
}
