package com.medibook.healthcare_appointment.controller;


import com.medibook.healthcare_appointment.Dto.request.AppointmentRequestDto;
import com.medibook.healthcare_appointment.Dto.request.ReassignDoctorRequestDto;
import com.medibook.healthcare_appointment.Dto.response.AppointmentDto;
import com.medibook.healthcare_appointment.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @GetMapping
    public ResponseEntity<List<AppointmentDto>> getAllAppointments(){
        return ResponseEntity.ok(appointmentService.getAllAppointments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppointmentDto> getByAppointmentId(@PathVariable Long id){
        return ResponseEntity.ok(appointmentService.getAppointmentById(id));
    }

    @PostMapping
    public ResponseEntity<AppointmentDto> addAppointment(@RequestBody AppointmentRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(appointmentService.addAppointment(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AppointmentDto> updateAppointment(@PathVariable Long id,
                                                 @RequestBody AppointmentRequestDto dto){
        return ResponseEntity.ok(appointmentService.updateAppointment(id,dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<AppointmentDto> partialUpdateAppointment(@PathVariable Long id,
                                                        @RequestBody Map<String,Object> updates){
        return ResponseEntity.ok(appointmentService.partialUpdateAppointment(id,updates));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id){
        appointmentService.deleteAppointmentById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/reassign/{appointmentId}")
    public ResponseEntity<AppointmentDto> reassignDoctor(@PathVariable Long appointmentId, @RequestBody @Valid ReassignDoctorRequestDto dto) {
        return ResponseEntity.ok(appointmentService.reassignDoctor(appointmentId, dto.getDoctorId(), dto.getTimeSlotId()));
    }
}