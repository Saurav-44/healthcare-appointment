package com.medibook.healthcare_appointment.Dto.response;

import com.medibook.healthcare_appointment.model.User;
import lombok.*;

@Data
@RequiredArgsConstructor
public class LoginResponseDto {

    String jwt;
    Long userId;


    public LoginResponseDto(String jwt, Long userId) {
        this.jwt = jwt;
        this.userId = userId;
    }

}
