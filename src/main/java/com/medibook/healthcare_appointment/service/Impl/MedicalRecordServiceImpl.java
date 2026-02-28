package com.medibook.healthcare_appointment.service.Impl;

import com.medibook.healthcare_appointment.Dto.request.MedicalRecordRequestDto;
import com.medibook.healthcare_appointment.Dto.response.MedicalRecordDto;
import com.medibook.healthcare_appointment.model.MedicalRecord;
import com.medibook.healthcare_appointment.model.Patient;
import com.medibook.healthcare_appointment.repository.MedicalRecordRepository;
import com.medibook.healthcare_appointment.repository.PatientRepository;
import com.medibook.healthcare_appointment.service.MedicalRecordService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MedicalRecordServiceImpl implements MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    @Override
    public MedicalRecordDto addRecord(MedicalRecordRequestDto dto) {
        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new EntityNotFoundException("Patient not found"));

        MedicalRecord record = modelMapper.map(dto, MedicalRecord.class);
        record.setPatient(patient);

        record = medicalRecordRepository.save(record);
        return modelMapper.map(record, MedicalRecordDto.class);
    }

    @Override
    public List<MedicalRecordDto> getAllRecords() {
        return medicalRecordRepository.findAll()
                .stream()
                .map(r -> modelMapper.map(r, MedicalRecordDto.class))
                .toList();
    }

    @Override
    public MedicalRecordDto getRecordById(Long id) {

        MedicalRecord record = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Medical record id " + id + " not found"));

        return modelMapper.map(record, MedicalRecordDto.class);
    }

    @Override
    public MedicalRecordDto updateRecord(Long id, MedicalRecordRequestDto dto) {
        MedicalRecord record = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Record Id: " + id + " not found"));

        record.setDiagnosis(dto.getDiagnosis());
        record.setPrescription(dto.getPrescription());
        record.setCreatedDate(dto.getCreatedDate());

        if(dto.getPatientId() != null) {
            Patient patient = patientRepository.findById(dto.getPatientId())
                    .orElseThrow(() -> new EntityNotFoundException("Patient not found"));
            record.setPatient(patient);
        }

        MedicalRecord saved = medicalRecordRepository.save(record);

        return modelMapper.map(saved, MedicalRecordDto.class);
    }

    @Override
    public void deleteRecord(Long id) {
        medicalRecordRepository.deleteById(id);
    }


}