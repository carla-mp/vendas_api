package com.carla.vendasapi.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record ValidarOtpRequest(
        @NotBlank(message = "O codigo OTP e obrigatorio")
        @Pattern(regexp = "\\d{6}", message = "O codigo OTP deve possuir exatamente 6 digitos")
        String codigo
) {
}
