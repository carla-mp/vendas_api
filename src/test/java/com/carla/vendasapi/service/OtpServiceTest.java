package com.carla.vendasapi.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.carla.vendasapi.dto.response.OtpResponse;
import com.carla.vendasapi.dto.response.ValidacaoOtpResponse;
import com.carla.vendasapi.exception.OtpException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

class OtpServiceTest {

    private OtpService otpService;

    @BeforeEach
    void setUp() {
        otpService = new OtpService();
        autenticarUsuario("admin");
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void deveGerarOtpComExatamenteSeisDigitos() {
        OtpResponse response = otpService.gerarOtp();

        assertTrue(response.codigo().matches("\\d{6}"));
    }

    @Test
    void deveValidarOtpCorreto() {
        OtpResponse otp = otpService.gerarOtp();

        ValidacaoOtpResponse response = otpService.validarOtp(otp.codigo());

        assertTrue(response.validado());
    }

    @Test
    void deveRejeitarOtpInvalido() {
        otpService.gerarOtp();

        assertThrows(OtpException.class, () -> otpService.validarOtp("000000"));
    }

    @Test
    void deveImpedirReutilizacaoDoMesmoOtpAposValidacao() {
        OtpResponse otp = otpService.gerarOtp();

        assertDoesNotThrow(() -> otpService.validarOtp(otp.codigo()));
        assertThrows(OtpException.class, () -> otpService.validarOtp(otp.codigo()));
    }

    @Test
    void deveAssociarOtpAoUsuarioAutenticadoAtual() {
        OtpResponse otpAdmin = otpService.gerarOtp();

        autenticarUsuario("outro_usuario");
        otpService.gerarOtp();

        assertThrows(OtpException.class, () -> otpService.validarOtp(otpAdmin.codigo()));

        autenticarUsuario("admin");
        ValidacaoOtpResponse response = otpService.validarOtp(otpAdmin.codigo());

        assertTrue(response.validado());
    }

    private void autenticarUsuario(String username) {
        UsernamePasswordAuthenticationToken authentication =
                UsernamePasswordAuthenticationToken.authenticated(username, null, null);
        SecurityContextHolder.getContext().setAuthentication(authentication);
    }
}
