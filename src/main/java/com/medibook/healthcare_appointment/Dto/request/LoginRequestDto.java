package com.medibook.healthcare_appointment.Dto.request;

import com.medibook.healthcare_appointment.enums.RoleType;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class LoginRequestDto {

    private String username;

    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    public LoginRequestDto(String password, String username) {
        this.password = password;
        this.username = username;
    }

}
