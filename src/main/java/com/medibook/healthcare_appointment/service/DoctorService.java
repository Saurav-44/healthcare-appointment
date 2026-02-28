package com.medibook.healthcare_appointment.service;

import com.medibook.healthcare_appointment.Dto.response.DoctorDto;
import com.medibook.healthcare_appointment.Dto.request.DoctorRequestDto;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;

public interface DoctorService {
     List<DoctorDto> getAllDoctors();

     DoctorDto getDoctorById(Long id);

     DoctorDto addDoctor(DoctorRequestDto dto);

     DoctorDto updateDoctor(Long id, DoctorRequestDto dto);

     DoctorDto partialUpdateDoctor(Long id, Map<String, Object> updates);

     void deleteDoctorById(Long id);
}
