package com.carla.vendasapi.dto.request;

import com.carla.vendasapi.entity.FormaPagamento;
import com.carla.vendasapi.entity.StatusVenda;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record VendaRequest(
        Long id,

        @NotBlank(message = "O cliente e obrigatorio")
        String cliente,

        @NotNull(message = "A data da venda e obrigatoria")
        LocalDate dataVenda,

        @NotNull(message = "O valor total e obrigatorio")
        @Positive(message = "O valor total deve ser maior que zero")
        BigDecimal valorTotal,

        @NotNull(message = "O status e obrigatorio")
        StatusVenda status,

        @NotNull(message = "A forma de pagamento e obrigatoria")
        FormaPagamento formaPagamento,

        String observacao,

        @Valid
        @NotEmpty(message = "A venda deve possuir pelo menos um item")
        List<VendaItemRequest> itens
) {
}
