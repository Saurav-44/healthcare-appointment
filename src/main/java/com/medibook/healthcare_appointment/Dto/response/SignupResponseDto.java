package com.medibook.healthcare_appointment.Dto.response;

import com.medibook.healthcare_appointment.enums.RoleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignupResponseDto {

    private Long id;
    private String username;


}
