package com.medibook.healthcare_appointment.service;

import com.medibook.healthcare_appointment.Dto.request.AppointmentRequestDto;
import com.medibook.healthcare_appointment.Dto.response.AppointmentDto;
import jakarta.validation.Valid;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

public interface AppointmentService {
     List<AppointmentDto> getAllAppointments();

     AppointmentDto getAppointmentById(Long id);

     AppointmentDto addAppointment(AppointmentRequestDto dto);

     AppointmentDto updateAppointment(Long id, AppointmentRequestDto dto);

     AppointmentDto partialUpdateAppointment(Long id, Map<String, Object> updates);

     void deleteAppointmentById(Long id);

     AppointmentDto reassignDoctor(Long appointmentId, Long doctorId, Long slotId);

}
