package com.medibook.healthcare_appointment.service.Impl;

import com.medibook.healthcare_appointment.Dto.request.PatientRequestDto;
import com.medibook.healthcare_appointment.Dto.response.PatientDto;
import com.medibook.healthcare_appointment.model.Patient;
import com.medibook.healthcare_appointment.repository.PatientRepository;
import com.medibook.healthcare_appointment.service.PatientService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;


    @Override
    public List<PatientDto> getAllPatients() {
        List<Patient> patients = patientRepository.findAll();
        return patients
                .stream()
                .map(patient -> modelMapper.map(patient, PatientDto.class))
                .toList();
    }

    @Override
    public PatientDto updatePatient(Long id, PatientRequestDto patientRequestDto) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Patient id " + id + " not found."));
        modelMapper.map(patientRequestDto, patient);
        patient = patientRepository.save(patient);
        return modelMapper.map(patient, PatientDto.class);
    }

    @Override
    public void deletePatientById(Long id) {
        if(!patientRepository.existsById(id)) {
            throw new EntityNotFoundException("Patient does not exist id: " + id);
        }
        patientRepository.deleteById(id);
    }

    @Override
    public PatientDto updatePartialPatient(Long id, Map<String, Object> updates) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Patient id " + id + " not found."));

        updates.forEach((field, value) -> {
            switch (field) {
                case "username" :
                    patient.setUsername((String) value);
                    break;
                case "password" :
                    patient.setPassword((String) value);
                    break;
                case "email" :
                    patient.setEmail((String) value);
                    break;
                case "phone" :
                    patient.setPhone((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Field is not supported.");
            }
        });

        Patient savedPatient = patientRepository.save(patient);
        return modelMapper.map(patient, PatientDto.class);
    }

    @Override
    public PatientDto addPatient(PatientRequestDto patientRequestDto) {
        Patient newPatient = modelMapper.map(patientRequestDto,Patient.class);
        Patient patient = patientRepository.save(newPatient);
        return modelMapper.map(patient, PatientDto.class);
    }

    @Override
    public PatientDto getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Patient id " + id + " not found."));

        return modelMapper.map(patient, PatientDto.class);
    }





}
