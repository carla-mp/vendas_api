package com.carla.vendasapi.dto.response;

import java.util.List;

public record ErroResponse(
        int status,
        String erro,
        String mensagem,
        List<CampoErroResponse> campos
) {
}
