package com.medibook.healthcare_appointment.service;

import com.medibook.healthcare_appointment.Dto.request.MedicalRecordRequestDto;
import com.medibook.healthcare_appointment.Dto.response.MedicalRecordDto;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

public interface MedicalRecordService {
     List<MedicalRecordDto> getAllRecords();

     MedicalRecordDto addRecord(MedicalRecordRequestDto dto);

     void deleteRecord(Long id);

     MedicalRecordDto getRecordById(Long id);

     MedicalRecordDto updateRecord(Long id, MedicalRecordRequestDto dto);
}
