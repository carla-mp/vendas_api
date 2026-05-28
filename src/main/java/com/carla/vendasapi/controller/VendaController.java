package com.carla.vendasapi.controller;

import com.carla.vendasapi.dto.request.VendaRequest;
import com.carla.vendasapi.dto.response.VendaResponse;
import com.carla.vendasapi.service.ResultadoVenda;
import com.carla.vendasapi.service.VendaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/vendas")
@RequiredArgsConstructor
public class VendaController {

    private final VendaService vendaService;

    @PostMapping
    public ResponseEntity<VendaResponse> salvarOuAtualizar(@Valid @RequestBody VendaRequest request) {
        ResultadoVenda resultado = vendaService.salvarOuAtualizar(request);
        HttpStatus status = resultado.criada() ? HttpStatus.CREATED : HttpStatus.OK;

        return ResponseEntity.status(status).body(resultado.venda());
    }
}
