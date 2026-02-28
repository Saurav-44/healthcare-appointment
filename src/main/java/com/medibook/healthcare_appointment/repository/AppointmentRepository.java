package com.medibook.healthcare_appointment.repository;

import com.medibook.healthcare_appointment.enums.AppointmentStatusType;
import com.medibook.healthcare_appointment.model.Appointment;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatientId(Long patientId);

    List<Appointment> findByDoctorId(Long doctorId);

    List<Appointment> findByAppointmentDate(LocalDate date);

    List<Appointment> findByStatus(AppointmentStatusType status);

    // doctor + date
    List<Appointment> findByDoctorIdAndAppointmentDate(Long doctorId, LocalDate date);

    // custom query → upcoming appointments
    @Query("select a from Appointment a where a.appointmentDate >= :today")
    List<Appointment> findUpcoming(@Param("today") LocalDate today);


    // update status
    @Transactional
    @Modifying
    @Query("update Appointment a set a.status = :status where a.id = :id")
    int updateStatus(@Param("status") AppointmentStatusType status, @Param("id") Long id);

}
