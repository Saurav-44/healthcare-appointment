package com.medibook.healthcare_appointment.repository;

import com.medibook.healthcare_appointment.enums.DayOfWeekType;
import com.medibook.healthcare_appointment.model.TimeSlot;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {

    List<TimeSlot> findByDoctorId(Long doctorId);

    List<TimeSlot> findByDayOfWeek(DayOfWeekType day);

    // available slots
    List<TimeSlot> findByIsAvailableTrue();

    // doctor + day
    List<TimeSlot> findByDoctorIdAndDayOfWeek(Long doctorId, DayOfWeekType day);

    // custom → available slots for doctor
    @Query("select t from TimeSlot t where t.doctor.id = :doctorId and t.isAvailable = true")
    List<TimeSlot> findAvailableSlots(@Param("doctorId") Long doctorId);

    // update availability
    @Transactional
    @Modifying
    @Query("update TimeSlot t set t.isAvailable = false where t.id = :id")
    int markSlotBooked(@Param("id") Long id);

    @Query("SELECT t FROM TimeSlot t JOIN FETCH t.doctor")
    List<TimeSlot> findAllSlotWithDoctor();

}
