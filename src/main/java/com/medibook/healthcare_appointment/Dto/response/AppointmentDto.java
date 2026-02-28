package com.medibook.healthcare_appointment.Dto.response;

import com.medibook.healthcare_appointment.enums.AppointmentStatusType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentDto {

    private Long id;
    private Long patientId;
    private Long doctorId;
    private LocalDate appointmentDate;
    private String timeSlot;
    private AppointmentStatusType status;
    private String notes;
}