package com.medibook.healthcare_appointment.repository;

import com.medibook.healthcare_appointment.Dto.response.PatientRecordCountResponseDto;
import com.medibook.healthcare_appointment.model.MedicalRecord;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {

    List<MedicalRecord> findByPatientId(Long patientId);

    // find by diagnosis
    List<MedicalRecord> findByDiagnosis(String diagnosis);

    // find by date
    List<MedicalRecord> findByCreatedDate(LocalDate date);

    // latest record of patient
    @Query("select m from MedicalRecord m where m.patient.id = :pid order by m.createdDate desc")
    List<MedicalRecord> findLatestRecord(@Param("pid") Long patientId);

    // count records per patient
    @Query("select new com.medibook.healthcare_appointment.Dto.response.PatientRecordCountResponseDto(m.patient.id, m.patient.username, count(m)) from MedicalRecord m group by m.patient.id")
    List<PatientRecordCountResponseDto> countRecordsPerPatient();

    // update prescription
    @Transactional
    @Modifying
    @Query("update MedicalRecord m set m.prescription = :p where m.id = :id")
    int updatePrescription(@Param("p") String prescription, @Param("id") Long id);

}
