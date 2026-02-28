package com.medibook.healthcare_appointment.Dto.request;

import com.medibook.healthcare_appointment.enums.AppointmentStatusType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentRequestDto {

    @NotNull(message = "Patient Id is required")
    private Long patientId;

    @NotNull(message = "Doctor Id is required")
    private Long doctorId;

    @NotNull(message = "TimeSlot Id required")
    private Long timeSlotId;

    @NotNull(message = "Appointment date is required")
    private LocalDate appointmentDate;

    @NotNull(message = "Status is required")
    private AppointmentStatusType status;

    @Size(max = 200, message = "Notes cannot exceed 200 characters")
    private String notes;


}