package com.medibook.healthcare_appointment.Dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReassignDoctorRequestDto {

    private Long doctorId;
    private Long timeSlotId;


}
