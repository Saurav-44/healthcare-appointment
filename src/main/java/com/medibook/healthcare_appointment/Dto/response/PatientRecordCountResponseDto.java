package com.medibook.healthcare_appointment.Dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PatientRecordCountResponseDto {

    private Long id;
    private String username;
    private Long count;

}
