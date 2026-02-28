package com.medibook.healthcare_appointment.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Table(name = "medical_records")
@Getter
@Setter
@ToString
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String diagnosis;

    private String prescription;

    @Column(name = "created_date")
    private LocalDate createdDate;

    @PrePersist
    public void setCreatedDate() {
        this.createdDate = LocalDate.now();
    }

    @ManyToOne
    private Patient patient;
}

