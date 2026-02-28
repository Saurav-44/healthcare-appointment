package com.medibook.healthcare_appointment.service;

import com.medibook.healthcare_appointment.Dto.request.TimeSlotRequestDto;
import com.medibook.healthcare_appointment.Dto.response.TimeSlotDto;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface TimeSlotService {
     List<TimeSlotDto> getAllTimeSlots();

     TimeSlotDto addTimeSlot(TimeSlotRequestDto dto);

     void deleteTimeSlot(Long id);

     TimeSlotDto getTimeSlotById(Long id);

     TimeSlotDto updateTimeSlot(Long id, TimeSlotRequestDto dto);
}
