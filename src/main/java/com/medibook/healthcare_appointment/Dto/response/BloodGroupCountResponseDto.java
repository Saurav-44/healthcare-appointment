package com.medibook.healthcare_appointment.Dto.response;

import com.medibook.healthcare_appointment.enums.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodGroupCountResponseDto {

    private BloodGroupType bloodGroupType;
    private Long count;

}
