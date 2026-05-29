package com.carla.vendasapi.controller;

import com.carla.vendasapi.dto.request.ValidarOtpRequest;
import com.carla.vendasapi.dto.response.OtpResponse;
import com.carla.vendasapi.dto.response.ValidacaoOtpResponse;
import com.carla.vendasapi.service.OtpService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final OtpService otpService;

    @PostMapping("/otp")
    public OtpResponse gerarOtp() {
        return otpService.gerarOtp();
    }

    @PostMapping("/validar-otp")
    public ValidacaoOtpResponse validarOtp(@Valid @RequestBody ValidarOtpRequest request) {
        return otpService.validarOtp(request.codigo());
    }
}
