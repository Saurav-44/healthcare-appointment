package com.medibook.healthcare_appointment.Dto.response;

import com.medibook.healthcare_appointment.enums.DayOfWeekType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TimeSlotDto {

    private Long id;
    private Long doctorId;
    private DayOfWeekType dayOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;
    private boolean isAvailable;
}