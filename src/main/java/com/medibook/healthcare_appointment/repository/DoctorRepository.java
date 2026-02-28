package com.medibook.healthcare_appointment.repository;

import com.medibook.healthcare_appointment.Dto.response.DoctorSpecializationCountResponseDto;
import com.medibook.healthcare_appointment.enums.DoctorSpecialization;
import com.medibook.healthcare_appointment.model.Doctor;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    List<Doctor> findByDoctorSpecialization(DoctorSpecialization specialization);

    List<Doctor> findByExperienceGreaterThan(int exp);

    List<Doctor> findByConsultationFeeLessThan(double fee);

    @Query("select d from Doctor d where d.experience >= :exp")
    List<Doctor> findSeniorDoctors(@Param("exp") int exp);


    @Query("select new com.medibook.healthcare_appointment.Dto.response.DoctorSpecializationCountResponseDto(d.name, d.doctorSpecialization, count(d)) from Doctor d group by d.doctorSpecialization")
    List<DoctorSpecializationCountResponseDto> countDoctorsBySpecialization();


    @Transactional
    @Modifying
    @Query("update Doctor d set d.consultationFee = :fee where d.id = :id")
    int updateConsultationFee(@Param("fee") double fee, @Param("id") Long id);

    @Query("SELECT DISTINCT d FROM Doctor d JOIN FETCH d.appointments")
    List<Doctor> findAllDoctorWithAppointment();
}
