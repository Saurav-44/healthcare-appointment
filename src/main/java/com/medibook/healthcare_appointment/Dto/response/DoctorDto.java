package com.medibook.healthcare_appointment.Dto.response;

import com.medibook.healthcare_appointment.enums.DoctorSpecialization;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorDto {

    private Long id;
    private Long name;
    private DoctorSpecialization doctorSpecialization;
    private int experience;
    private double consultationFee;
}