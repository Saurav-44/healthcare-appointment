package com.medibook.healthcare_appointment.service;

import com.medibook.healthcare_appointment.Dto.request.PatientRequestDto;
import com.medibook.healthcare_appointment.Dto.response.PatientDto;

import java.util.List;
import java.util.Map;


public interface PatientService {

    PatientDto addPatient(PatientRequestDto patientRequestDto);

    PatientDto getPatientById(Long id);

    List<PatientDto> getAllPatients();

    PatientDto updatePatient(Long id, PatientRequestDto patientRequestDto);

    void deletePatientById(Long id);

    PatientDto updatePartialPatient(Long id, Map<String, Object> updates);
}
