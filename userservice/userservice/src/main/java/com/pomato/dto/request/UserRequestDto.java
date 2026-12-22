
package com.pomato.dto.request;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class UserRequestDto {

    @NotBlank(message = "First name can't be blank.")
    @Pattern(
            regexp = "^[a-zA-Z ]+$",
            message = "First name can contain only letters and spaces."
    )
    @Size(min = 2, max = 50)
    private String firstName;


    @NotBlank(message = "Last name can't be blank.")
    @Pattern(
            regexp = "^[a-zA-Z ]+$",
            message = "Last name can contain only letters and spaces."
    )
    @Size(min = 2, max = 50)
    private String lastName;


    @NotBlank(message = "Email can't be blank.")
    @Email(message = "Please provide a valid email address.")
    private String email;


    @NotBlank(message = "Password can't be blank.")
    @Size(min = 8, max = 72)
    private String password;


    @NotBlank(message = "Phone number can't be blank.")
    @Pattern(
            regexp = "^[6-9][0-9]{9}$",
            message = "Invalid Indian mobile number."
    )
    private String phoneNo;


    @NotNull(message = "Date of birth can't be null.")
    @Past(message = "Date of birth must be in the past.")
    private LocalDate dateOfBirth;
}
