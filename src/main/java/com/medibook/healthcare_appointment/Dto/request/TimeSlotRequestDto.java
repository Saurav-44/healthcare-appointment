package com.medibook.healthcare_appointment.Dto.request;

import com.medibook.healthcare_appointment.enums.DayOfWeekType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TimeSlotRequestDto {


    @NotNull(message = "Doctor Id is required")
    private Long doctorId;

    @NotNull(message = "Day is required")
    private DayOfWeekType dayOfWeek;

    @NotNull(message = "Start time is required")
    private LocalTime startTime;

    @NotNull(message = "End time is required")
    private LocalTime endTime;


}