package com.carla.vendasapi.dto.response;

import com.carla.vendasapi.entity.FormaPagamento;
import com.carla.vendasapi.entity.StatusVenda;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record VendaResponse(
        Long id,
        String cliente,
        LocalDate dataVenda,
        BigDecimal valorTotal,
        StatusVenda status,
        FormaPagamento formaPagamento,
        String observacao,
        List<VendaItemResponse> itens
) {
}
