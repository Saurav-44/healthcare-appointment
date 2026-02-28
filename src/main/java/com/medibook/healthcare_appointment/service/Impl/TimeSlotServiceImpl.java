package com.medibook.healthcare_appointment.service.Impl;

import com.medibook.healthcare_appointment.Dto.request.TimeSlotRequestDto;
import com.medibook.healthcare_appointment.Dto.response.TimeSlotDto;
import com.medibook.healthcare_appointment.model.Doctor;
import com.medibook.healthcare_appointment.model.TimeSlot;
import com.medibook.healthcare_appointment.repository.DoctorRepository;
import com.medibook.healthcare_appointment.repository.TimeSlotRepository;
import com.medibook.healthcare_appointment.service.TimeSlotService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TimeSlotServiceImpl implements TimeSlotService {

    private final TimeSlotRepository timeSlotRepository;
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<TimeSlotDto> getAllTimeSlots() {
        return timeSlotRepository.findAll()
                .stream()
                .map(t -> modelMapper.map(t, TimeSlotDto.class))
                .toList();
    }

    @Override
    public TimeSlotDto getTimeSlotById(Long id) {

        TimeSlot slot = timeSlotRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("TimeSlot id " + id + " not found"));

        return modelMapper.map(slot, TimeSlotDto.class);
    }

    @Override
    public TimeSlotDto updateTimeSlot(Long id, TimeSlotRequestDto dto) {

        TimeSlot slot = timeSlotRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("TimeSlot id " + id + " not found"));

        // update doctor if changed
        if(dto.getDoctorId() != null){
            Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                    .orElseThrow(() -> new EntityNotFoundException("Doctor not found"));
            slot.setDoctor(doctor);
        }

        // update fields
        slot.setDayOfWeek(dto.getDayOfWeek());
        slot.setStartTime(dto.getStartTime());
        slot.setEndTime(dto.getEndTime());

        // save
        TimeSlot updated = timeSlotRepository.save(slot);

        return modelMapper.map(updated, TimeSlotDto.class);
    }

    @Override
    public TimeSlotDto addTimeSlot(TimeSlotRequestDto dto) {
        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found"));

        TimeSlot slot = modelMapper.map(dto, TimeSlot.class);
        slot.setDoctor(doctor);

        slot = timeSlotRepository.save(slot);
        return modelMapper.map(slot, TimeSlotDto.class);
    }

    @Override
    public void deleteTimeSlot(Long id) {
        timeSlotRepository.deleteById(id);
    }
}