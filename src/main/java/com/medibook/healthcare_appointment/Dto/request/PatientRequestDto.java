package com.medibook.healthcare_appointment.Dto.request;

import com.medibook.healthcare_appointment.enums.BloodGroupType;
import com.medibook.healthcare_appointment.enums.GenderType;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PatientRequestDto {

    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 10, message = "Name must be of length 3 to 10 characters")
    private String username;

    @NotBlank(message = "Password is required")
    private String password;

    @Email
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Phone number must be a valid 10-digit"
    )
    private String phone;

    @NotNull(message = "Birth date is required")
    private LocalDate birthDate;

    private GenderType genderType;

    private BloodGroupType bloodGroup;

    private int age;


}
