package com.Sohaibbadaha.Login.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record RegistrationRequestRecord(
        String firstname,
        String lastname,
        String email,
        String password
) {
}
