package com.carla.vendasapi.service;

import com.carla.vendasapi.dto.response.OtpResponse;
import com.carla.vendasapi.dto.response.ValidacaoOtpResponse;
import com.carla.vendasapi.exception.OtpException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class OtpService {

    private static final int TEMPO_EXPIRACAO_MINUTOS = 5;
    private static final int LIMITE_CODIGO_OTP = 1_000_000;

    private final SecureRandom secureRandom = new SecureRandom();
    private final Map<String, OtpGerado> otpsPorUsuario = new ConcurrentHashMap<>();

    public OtpResponse gerarOtp() {
        String usuario = obterUsuarioAutenticado();
        String codigo = gerarCodigo();
        LocalDateTime expiraEm = LocalDateTime.now().plusMinutes(TEMPO_EXPIRACAO_MINUTOS);

        otpsPorUsuario.put(usuario, new OtpGerado(codigo, expiraEm));

        return new OtpResponse(codigo, expiraEm);
    }

    public ValidacaoOtpResponse validarOtp(String codigo) {
        String usuario = obterUsuarioAutenticado();
        OtpGerado otpGerado = otpsPorUsuario.get(usuario);

        if (otpGerado == null || !otpGerado.codigo().equals(codigo)) {
            throw new OtpException("Codigo OTP invalido");
        }

        if (otpGerado.expirado()) {
            otpsPorUsuario.remove(usuario);
            throw new OtpException("Codigo OTP expirado");
        }

        otpsPorUsuario.remove(usuario);
        return new ValidacaoOtpResponse(true);
    }

    private String gerarCodigo() {
        return String.format("%06d", secureRandom.nextInt(LIMITE_CODIGO_OTP));
    }

    private String obterUsuarioAutenticado() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getName())) {
            throw new OtpException("Usuario autenticado nao encontrado");
        }

        return authentication.getName();
    }

    private record OtpGerado(String codigo, LocalDateTime expiraEm) {

        private boolean expirado() {
            return LocalDateTime.now().isAfter(expiraEm);
        }
    }
}
