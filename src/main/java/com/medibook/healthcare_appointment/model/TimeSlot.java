package com.medibook.healthcare_appointment.model;

import com.medibook.healthcare_appointment.enums.DayOfWeekType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "time_slots")
@Getter
@Setter
@ToString
public class TimeSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private DayOfWeekType dayOfWeek;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    private boolean isAvailable = true;

    @ManyToOne(fetch = FetchType.LAZY)
    private Doctor doctor;

    @OneToMany(mappedBy = "timeSlot", fetch = FetchType.LAZY)
    private List<Appointment> appointments = new ArrayList<>();

}
