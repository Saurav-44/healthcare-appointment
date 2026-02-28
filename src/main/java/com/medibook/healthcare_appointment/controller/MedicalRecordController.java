package com.medibook.healthcare_appointment.controller;


import com.medibook.healthcare_appointment.Dto.request.MedicalRecordRequestDto;
import com.medibook.healthcare_appointment.Dto.response.MedicalRecordDto;
import com.medibook.healthcare_appointment.service.MedicalRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/medicalrecords")
@RequiredArgsConstructor
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    @GetMapping
    public ResponseEntity<List<MedicalRecordDto>> getAllRecords(){
        return ResponseEntity.ok(medicalRecordService.getAllRecords());

    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicalRecordDto> getMedicalRecordById(@PathVariable Long id){
        return ResponseEntity.ok(medicalRecordService.getRecordById(id));
    }

    @PostMapping
    public ResponseEntity<MedicalRecordDto> addMedicalRecord(@RequestBody MedicalRecordRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(medicalRecordService.addRecord(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicalRecord(@PathVariable Long id){
        medicalRecordService.deleteRecord(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<MedicalRecordDto> updateRecord(@PathVariable Long id, @RequestBody MedicalRecordRequestDto dto){
        return ResponseEntity.ok(medicalRecordService.updateRecord(id, dto));
    }

//    @PatchMapping("/{id}")
//    public ResponseEntity<MedicalRecordDto> partialUpdateRecord(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
//        return ResponseEntity.ok(medicalRecordService.partialUpdateRecord(id, updates));
//    }
}