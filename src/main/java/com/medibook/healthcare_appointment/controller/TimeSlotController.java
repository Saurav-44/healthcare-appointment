package com.medibook.healthcare_appointment.controller;


import com.medibook.healthcare_appointment.Dto.request.TimeSlotRequestDto;
import com.medibook.healthcare_appointment.Dto.response.TimeSlotDto;
import com.medibook.healthcare_appointment.service.TimeSlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/timeslots")
@RequiredArgsConstructor
public class TimeSlotController {

    private final TimeSlotService timeSlotService;

    @GetMapping
    public ResponseEntity<List<TimeSlotDto>> getAllTimeSlots(){
        return ResponseEntity.ok(timeSlotService.getAllTimeSlots());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TimeSlotDto> getTimeSlotById(@PathVariable Long id){
        return ResponseEntity.ok(timeSlotService.getTimeSlotById(id));
    }

    @PostMapping
    public ResponseEntity<TimeSlotDto> addTimeSlot(@RequestBody TimeSlotRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(timeSlotService.addTimeSlot(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TimeSlotDto> updateTimeSlot(@PathVariable Long id, @RequestBody TimeSlotRequestDto dto){
        return ResponseEntity.ok(timeSlotService.updateTimeSlot(id,dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTimeSlot(@PathVariable Long id){
        timeSlotService.deleteTimeSlot(id);
        return ResponseEntity.noContent().build();
    }

//    @PatchMapping("/{id}")
//    public ResponseEntity<TimeSlotDto> partialUpdateTimeSlot(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
//
//        return ResponseEntity.ok(timeSlotService.partialUpdateTimeSlot(id, updates));
//    }
}