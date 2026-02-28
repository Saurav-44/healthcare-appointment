package com.medibook.healthcare_appointment.controller;


import com.medibook.healthcare_appointment.Dto.request.PatientRequestDto;
import com.medibook.healthcare_appointment.Dto.response.PatientDto;
import com.medibook.healthcare_appointment.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;
    private final ModelMapper modelMapper;


    @GetMapping
    public ResponseEntity<List<PatientDto>> getAllPatients() {
//        return ResponseEntity.status(HttpStatus.OK).body(patientService.getAllPatients());
        return ResponseEntity.ok(patientService.getAllPatients());
   }

   @GetMapping("/{id}")
    public ResponseEntity<PatientDto> getPatientById(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getPatientById(id));
   }

   @PostMapping("/register")
    public ResponseEntity<PatientDto> addpatient(@RequestBody @Valid PatientRequestDto patientRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(patientService.addPatient(patientRequestDto));
   }

   @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatientById(@PathVariable Long id) {
        patientService.deletePatientById(id);
        return ResponseEntity.noContent().build();
   }

   @PutMapping("/{id}")
    public ResponseEntity<PatientDto> updatePatient(@PathVariable Long id, @RequestBody PatientRequestDto patientRequestDto) {
        return ResponseEntity.ok(patientService.updatePatient(id, patientRequestDto));
   }

   @PatchMapping("{id}")
    public ResponseEntity<PatientDto> updatePartialPatient(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        return ResponseEntity.ok(patientService.updatePartialPatient(id ,updates));
   }


}
