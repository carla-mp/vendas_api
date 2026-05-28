package com.carla.vendasapi.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record VendaItemRequest(
        Long id,

        @NotNull(message = "O produto e obrigatorio")
        Long produtoId,

        @NotBlank(message = "A descricao do produto e obrigatoria")
        String descricaoProduto,

        @NotNull(message = "A quantidade e obrigatoria")
        @Positive(message = "A quantidade deve ser maior que zero")
        Integer quantidade,

        @NotNull(message = "O valor unitario e obrigatorio")
        @Positive(message = "O valor unitario deve ser maior que zero")
        BigDecimal valorUnitario,

        @NotNull(message = "O valor total do item e obrigatorio")
        @Positive(message = "O valor total do item deve ser maior que zero")
        BigDecimal valorTotal
) {
}
