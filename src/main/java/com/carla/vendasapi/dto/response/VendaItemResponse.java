package com.carla.vendasapi.dto.response;

import java.math.BigDecimal;

public record VendaItemResponse(
        Long id,
        Long produtoId,
        String descricaoProduto,
        Integer quantidade,
        BigDecimal valorUnitario,
        BigDecimal valorTotal
) {
}
