package com.medibook.healthcare_appointment.controller;

import com.medibook.healthcare_appointment.Dto.response.DoctorDto;
import com.medibook.healthcare_appointment.Dto.request.DoctorRequestDto;
import com.medibook.healthcare_appointment.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @GetMapping
    public ResponseEntity<List<DoctorDto>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorDto> getDoctorById(@PathVariable Long id){
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    @PostMapping
    public ResponseEntity<DoctorDto> addDoctor(@RequestBody DoctorRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.addDoctor(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoctorDto> updateDoctor(@PathVariable Long id,
                                                  @RequestBody DoctorRequestDto dto){
        return ResponseEntity.ok(doctorService.updateDoctor(id,dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<DoctorDto> partialUpdateDoctor(@PathVariable Long id,
                                                   @RequestBody Map<String,Object> updates){
        return ResponseEntity.ok(doctorService.partialUpdateDoctor(id,updates));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id){
        doctorService.deleteDoctorById(id);
        return ResponseEntity.noContent().build();
    }
}