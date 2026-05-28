package com.carla.vendasapi.dto.response;

import com.carla.vendasapi.entity.FormaPagamento;
import com.carla.vendasapi.entity.StatusVenda;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record VendaResponse(
        Long id,
        String cliente,
        LocalDateTime dataVenda,
        BigDecimal valorTotal,
        StatusVenda status,
        FormaPagamento formaPagamento,
        String observacao,
        List<VendaItemResponse> itens
) {
}
