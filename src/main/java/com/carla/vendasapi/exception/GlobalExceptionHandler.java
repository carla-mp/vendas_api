package com.carla.vendasapi.exception;

import com.carla.vendasapi.dto.response.CampoErroResponse;
import com.carla.vendasapi.dto.response.ErroResponse;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> tratarErroValidacao(MethodArgumentNotValidException exception) {
        List<CampoErroResponse> campos = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(this::toCampoErroResponse)
                .toList();

        ErroResponse response = new ErroResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Erro de validacao",
                "Existem campos invalidos na requisicao.",
                campos
        );

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErroResponse> tratarEntidadeNaoEncontrada(EntityNotFoundException exception) {
        ErroResponse response = new ErroResponse(
                HttpStatus.NOT_FOUND.value(),
                "Recurso nao encontrado",
                exception.getMessage(),
                List.of()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(OtpException.class)
    public ResponseEntity<ErroResponse> tratarErroOtp(OtpException exception) {
        ErroResponse response = new ErroResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Erro de OTP",
                exception.getMessage(),
                List.of()
        );

        return ResponseEntity.badRequest().body(response);
    }

    private CampoErroResponse toCampoErroResponse(FieldError fieldError) {
        return new CampoErroResponse(fieldError.getField(), fieldError.getDefaultMessage());
    }
}
