package com.carla.vendasapi.dto.response;

public record CampoErroResponse(
        String campo,
        String mensagem
) {
}
