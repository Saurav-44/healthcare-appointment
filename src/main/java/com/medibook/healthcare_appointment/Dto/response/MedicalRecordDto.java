package com.medibook.healthcare_appointment.Dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MedicalRecordDto {

    private Long id;
    private Long patientId;
    private String diagnosis;
    private String prescription;
    private LocalDate createdDate;
}