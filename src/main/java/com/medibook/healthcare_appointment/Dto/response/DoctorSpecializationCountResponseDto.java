package com.medibook.healthcare_appointment.Dto.response;

import com.medibook.healthcare_appointment.enums.DoctorSpecialization;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorSpecializationCountResponseDto {

    private String name;
    private DoctorSpecialization doctorSpecialization;
    private Long count;

}
