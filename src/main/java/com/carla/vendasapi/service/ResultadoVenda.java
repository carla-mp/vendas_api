package com.carla.vendasapi.service;

import com.carla.vendasapi.dto.response.VendaResponse;

public record ResultadoVenda(
        VendaResponse venda,
        boolean criada
) {
}
