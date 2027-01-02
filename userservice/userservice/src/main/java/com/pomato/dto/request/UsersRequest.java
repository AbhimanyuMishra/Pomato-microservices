
package com.pomato.dto.request;
import com.pomato.enums.Gender;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record UsersRequest(

        // First Name
        @NotBlank(message = "First name is required")
        @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
        @Pattern(
                regexp = "^[\\p{L}]+(?:['\\u2019-][\\p{L}]+)*$",
                message = "First name can contain only letters, hyphens and apostrophes"
        )
        String firstName,

        // Last Name (optional)
        @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
        @Pattern(
                regexp = "^[\\p{L}]+(?:['\\u2019-][\\p{L}]+)*$",
                message = "Last name can contain only letters, hyphens and apostrophes"
        )
        String lastName,

        // Email
        @NotBlank(message = "Email is required")
        @Email(message = "Please provide a valid email address")
        @Size(max = 254, message = "Email cannot exceed 254 characters")
        String email,

        // Phone (international E.164 format)
        @NotBlank(message = "Phone number is required")
        @Pattern(
                regexp = "^\\+[1-9]\\d{7,14}$",
                message = "Phone number must be in valid international format, e.g. +919876543210"
        )
        String phone,

        // Date of Birth
        @NotNull(message = "Date of birth is required")
        @Past(message = "Date of birth must be in the past")
        LocalDate dob,

        // Gender
        @NotNull(message = "Gender is required")
        Gender gender,

        // Profile Image URL (optional)
        @Size(max = 2048, message = "Profile image URL cannot exceed 2048 characters")
        @Pattern(
                regexp = "^https://.*$",
                message = "Profile image URL must start with https://"
        )
        String profileImageUrl

) {}
