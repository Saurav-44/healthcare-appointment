package com.medibook.healthcare_appointment.repository;

import com.medibook.healthcare_appointment.Dto.response.BloodGroupCountResponseDto;
import com.medibook.healthcare_appointment.enums.BloodGroupType;
import com.medibook.healthcare_appointment.model.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    List<Patient> findByUsername(String username);

    List<Patient> findByEmail(String email);

    List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);

    List<Patient> findByUsernameContaining(String username);

    List<Patient> findByBirthDateBetween(LocalDate startDate, LocalDate endDate);

    @Query("Select p from Patient p where p.bloodGroup = :bloodGroup")
    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroupType);

    @Query("select new com.medibook.healthcare_appointment.Dto.response.BloodGroupCountResponseDto(p.bloodGroup, Count(p)) from Patient p group by p.bloodGroup")
    List<BloodGroupCountResponseDto> countEachBloodGroupType(); //projection

    @Query("select p from Patient p where p.birthDate > :birthDate")
    List<Patient> findByBornAfterDate(@Param("birthDate") LocalDate birthDate);

    @Transactional
    @Modifying
    @Query("update Patient p set p.username = :username where p.id = :id")
    int updateNameWithId(@Param("username") String name, @Param("id") Long id);


    // N+1 problem optimizing with JPQL custom query
    @Query("SELECT DISTINCT p FROM Patient p JOIN FETCH p.records")
    List<Patient> findAllPatientWithRecord();

//    @Query("SELECT DISTINCT p FROM Patient p JOIN FETCH p.appointments")
//    List<Patient> findAllPatientWithAppointment();




}
