package com.medibook.healthcare_appointment.service.Impl;

import com.medibook.healthcare_appointment.Dto.request.AppointmentRequestDto;
import com.medibook.healthcare_appointment.Dto.response.AppointmentDto;
import com.medibook.healthcare_appointment.enums.AppointmentStatusType;
import com.medibook.healthcare_appointment.model.*;
import com.medibook.healthcare_appointment.repository.*;
import com.medibook.healthcare_appointment.service.AppointmentService;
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
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<AppointmentDto> getAllAppointments() {
        return appointmentRepository.findAll()
                .stream()
                .map(a -> modelMapper.map(a, AppointmentDto.class))
                .toList();
    }

    @Override
    public AppointmentDto getAppointmentById(Long id) {
        Appointment ap = appointmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found"));
        return modelMapper.map(ap, AppointmentDto.class);
    }

    @Override
    public AppointmentDto addAppointment(AppointmentRequestDto dto) {

        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new EntityNotFoundException("Patient not found"));

        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found"));

        // find timeslot
        TimeSlot slot = timeSlotRepository.findById(dto.getTimeSlotId())
                .orElseThrow(() -> new EntityNotFoundException("TimeSlot not found"));

        // check if slot available
        if (!slot.isAvailable()) {
            throw new RuntimeException("Time slot already booked");
        }

        // mark slot as booked
        slot.setAvailable(false);
        timeSlotRepository.save(slot);

        Appointment ap = modelMapper.map(dto, Appointment.class);
        ap.setPatient(patient);
        ap.setDoctor(doctor);
        ap.setTimeSlot(slot);

        ap = appointmentRepository.save(ap);

        return modelMapper.map(ap, AppointmentDto.class);
    }

    @Override
    public void deleteAppointmentById(Long id) {
        if(!appointmentRepository.existsById(id))
            throw new EntityNotFoundException("Appointment not found");
        appointmentRepository.deleteById(id);
    }



    @Override
    public AppointmentDto updateAppointment(Long id, AppointmentRequestDto dto) {

        Appointment ap = appointmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Appointment Id: " + id + " not found"));

        // updating fields
        ap.setAppointmentDate(dto.getAppointmentDate());
        ap.setStatus(dto.getStatus());
        ap.setNotes(dto.getNotes());

        if (dto.getPatientId() != null) {
            Patient patient = patientRepository.findById(dto.getPatientId())
                    .orElseThrow(() -> new EntityNotFoundException("Patient not found"));
            ap.setPatient(patient);
        }

        if (dto.getDoctorId() != null) {
            Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                    .orElseThrow(() -> new EntityNotFoundException("Doctor not found"));
            ap.setDoctor(doctor);
        }

        if (dto.getTimeSlotId() != null) {
            TimeSlot slot = timeSlotRepository.findById(dto.getTimeSlotId())
                    .orElseThrow(() -> new EntityNotFoundException("TimeSlot not found"));
            ap.setTimeSlot(slot);
        }

        Appointment saved = appointmentRepository.save(ap);
        return modelMapper.map(saved, AppointmentDto.class);
    }

    @Override
    public AppointmentDto partialUpdateAppointment(Long id, Map<String,Object> updates) {
        Appointment ap = appointmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found"));

        updates.forEach((k,v)->{
            switch(k){
                case "status" -> ap.setStatus((AppointmentStatusType) v);
                case "notes" -> ap.setNotes((String) v);
            }
        });

        appointmentRepository.save(ap);
        return modelMapper.map(ap,AppointmentDto.class);
    }

    @Override
    public AppointmentDto reassignDoctor(Long appointmentId, Long doctorId, Long slotId) {

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found with id: " + appointmentId));


        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found with id: " + doctorId));

        // find new slot
        TimeSlot newSlot = timeSlotRepository.findById(slotId)
                .orElseThrow(() -> new EntityNotFoundException("TimeSlot not found with id: " + slotId));

        // check slot available
        if (!newSlot.isAvailable()) {
            throw new RuntimeException("Selected slot already booked");
        }

        // free old slot if exists
        if (appointment.getTimeSlot() != null) {
            TimeSlot oldSlot = appointment.getTimeSlot();
            oldSlot.setAvailable(true);
            timeSlotRepository.save(oldSlot);
        }

        // assign new doctor + slot
        appointment.setDoctor(doctor);
        appointment.setTimeSlot(newSlot);

        // mark new slot booked
        newSlot.setAvailable(false);
        timeSlotRepository.save(newSlot);

        appointmentRepository.save(appointment);

        return modelMapper.map(appointment, AppointmentDto.class);
    }
}