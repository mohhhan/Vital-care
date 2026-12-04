package com.vitalcare.dto;

import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class RegistrationForm {
    @NotBlank(message = "Full name is required")
    @Size(max = 120)
    private String fullName;

    @NotNull(message = "Age is required")
    @Min(value = 1, message = "Age must be at least 1")
    @Max(value = 120, message = "Age must be 120 or less")
    private Integer age;

    @NotBlank(message = "Select a gender")
    @Pattern(regexp = "Male|Female|Other", message = "Select a valid gender")
    private String gender;

    @NotBlank(message = "Select a blood group")
    @Pattern(regexp = "A\\+|A-|B\\+|B-|AB\\+|AB-|O\\+|O-", message = "Select a valid blood group")
    private String bloodGroup;

    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^\\+?[0-9][0-9 \\-]{8,14}$", message = "Enter a valid mobile number")
    private String mobile;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    @Size(max = 190)
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 72, message = "Password must be 8-72 characters")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d).*$", message = "Password must contain a letter and a number")
    private String password;

    private List<String> conditions = new ArrayList<>();
}
