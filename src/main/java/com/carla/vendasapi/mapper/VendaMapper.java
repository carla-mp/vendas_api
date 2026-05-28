package com.carla.vendasapi.mapper;

import com.carla.vendasapi.dto.request.VendaItemRequest;
import com.carla.vendasapi.dto.request.VendaRequest;
import com.carla.vendasapi.dto.response.VendaItemResponse;
import com.carla.vendasapi.dto.response.VendaResponse;
import com.carla.vendasapi.entity.Venda;
import com.carla.vendasapi.entity.VendaItem;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class VendaMapper {

    public Venda toEntity(VendaRequest request) {
        Venda venda = Venda.builder()
                .id(request.id())
                .cliente(request.cliente())
                .dataVenda(request.dataVenda())
                .valorTotal(request.valorTotal())
                .status(request.status())
                .formaPagamento(request.formaPagamento())
                .observacao(request.observacao())
                .build();

        List<VendaItem> itens = request.itens().stream()
                .map(this::toEntity)
                .toList();
        itens.forEach(item -> {
            item.setVenda(venda);
            venda.getItens().add(item);
        });

        return venda;
    }

    public VendaItem toEntity(VendaItemRequest request) {
        return VendaItem.builder()
                .id(request.id())
                .produtoId(request.produtoId())
                .descricaoProduto(request.descricaoProduto())
                .quantidade(request.quantidade())
                .valorUnitario(request.valorUnitario())
                .valorTotal(request.valorTotal())
                .build();
    }

    public VendaResponse toResponse(Venda venda) {
        List<VendaItemResponse> itens = venda.getItens().stream()
                .map(this::toResponse)
                .toList();

        return new VendaResponse(
                venda.getId(),
                venda.getCliente(),
                venda.getDataVenda(),
                venda.getValorTotal(),
                venda.getStatus(),
                venda.getFormaPagamento(),
                venda.getObservacao(),
                itens
        );
    }

    public VendaItemResponse toResponse(VendaItem item) {
        return new VendaItemResponse(
                item.getId(),
                item.getProdutoId(),
                item.getDescricaoProduto(),
                item.getQuantidade(),
                item.getValorUnitario(),
                item.getValorTotal()
        );
    }
}
