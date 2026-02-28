package com.medibook.healthcare_appointment.Dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MedicalRecordRequestDto {

    @NotBlank(message = "Patient Id is required")
    private Long patientId;
    private String diagnosis;
    private String prescription;
    private LocalDate createdDate;
}