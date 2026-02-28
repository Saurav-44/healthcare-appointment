package com.medibook.healthcare_appointment.service.Impl;

import com.medibook.healthcare_appointment.Dto.request.DoctorRequestDto;
import com.medibook.healthcare_appointment.Dto.response.DoctorDto;
import com.medibook.healthcare_appointment.model.Doctor;
import com.medibook.healthcare_appointment.repository.DoctorRepository;
import com.medibook.healthcare_appointment.service.DoctorService;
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
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<DoctorDto> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(doc -> modelMapper.map(doc, DoctorDto.class))
                .toList();
    }

    @Override
    public DoctorDto getDoctorById(Long id) {
        Doctor doc = doctorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found"));
        return modelMapper.map(doc, DoctorDto.class);
    }

    @Override
    public DoctorDto addDoctor(DoctorRequestDto dto) {
        Doctor doctor = modelMapper.map(dto, Doctor.class);
        doctor = doctorRepository.save(doctor);
        return modelMapper.map(doctor, DoctorDto.class);
    }

    @Override
    public DoctorDto updateDoctor(Long id, DoctorRequestDto dto) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found"));

        modelMapper.map(dto, doctor);
        doctor = doctorRepository.save(doctor);
        return modelMapper.map(doctor, DoctorDto.class);
    }

    @Override
    public void deleteDoctorById(Long id) {
        if(!doctorRepository.existsById(id))
            throw new EntityNotFoundException("Doctor not found");
        doctorRepository.deleteById(id);
    }

    @Override
    public DoctorDto partialUpdateDoctor(Long id, Map<String,Object> updates) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found"));

        updates.forEach((field,value)->{
            switch(field){
                case "experience" -> doctor.setExperience((Integer)value);
                case "consultationFee" -> doctor.setConsultationFee((Double)value);
            }
        });

        doctorRepository.save(doctor);
        return modelMapper.map(doctor,DoctorDto.class);
    }
}