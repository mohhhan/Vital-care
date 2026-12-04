package com.vitalcare.controller;

import com.vitalcare.dto.RegistrationForm;
import com.vitalcare.exception.DuplicateEmailException;
import com.vitalcare.service.RegistrationService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {
    private final RegistrationService registration;

    public AuthController(RegistrationService registration) {
        this.registration = registration;
    }

    @ModelAttribute("conditionOptions")
    public List<String> conditionOptions() {
        return RegistrationService.CONDITION_OPTIONS;
    }

    @ModelAttribute("genders")
    public List<String> genders() {
        return List.of("Male", "Female", "Other");
    }

    @ModelAttribute("bloodGroups")
    public List<String> bloodGroups() {
        return List.of("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-");
    }

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("form", new RegistrationForm());
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("form") RegistrationForm form, BindingResult result) {
        if (result.hasErrors()) {
            return "auth/register";
        }
        try {
            registration.register(form);
        } catch (DuplicateEmailException e) {
            result.rejectValue("email", "duplicate", e.getMessage());
            return "auth/register";
        }
        return "redirect:/login?registered";
    }
}
