package com.medibook.healthcare_appointment.Dto.request;

import com.medibook.healthcare_appointment.enums.DoctorSpecialization;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorRequestDto {

    @NotNull(message = "Name is required")
    private String name;

    @NotNull(message = "Specialization is required")
    private DoctorSpecialization doctorSpecialization;

    @Min(1)
    private int experience;

    private double consultationFee;

}