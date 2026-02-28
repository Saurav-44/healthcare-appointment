package com.medibook.healthcare_appointment.Dto.response;

import com.medibook.healthcare_appointment.enums.GenderType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class PatientDto {

    private Long id;
    private String username;
    private String password;
    private String email;
    private String phone;
    private int age;
    private GenderType genderType;
    private LocalDate createdAt;

}
