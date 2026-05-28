package com.carla.vendasapi.service;

import com.carla.vendasapi.dto.request.VendaRequest;
import com.carla.vendasapi.dto.response.VendaResponse;
import com.carla.vendasapi.entity.Venda;
import com.carla.vendasapi.entity.VendaItem;
import com.carla.vendasapi.mapper.VendaMapper;
import com.carla.vendasapi.repository.VendaRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VendaService {

    private final VendaRepository vendaRepository;
    private final VendaMapper vendaMapper;

    @Transactional
    public ResultadoVenda salvarOuAtualizar(VendaRequest request) {
        boolean criada = request.id() == null;
        Venda venda = criada
                ? new Venda()
                : buscarVenda(request.id());

        atualizarDados(venda, request);

        Venda vendaSalva = vendaRepository.save(venda);
        VendaResponse response = vendaMapper.toResponse(vendaSalva);
        return new ResultadoVenda(response, criada);
    }

    private Venda buscarVenda(Long id) {
        return vendaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Venda nao encontrada"));
    }

    private void atualizarDados(Venda venda, VendaRequest request) {
        venda.setCliente(request.cliente());
        venda.setDataVenda(request.dataVenda());
        venda.setValorTotal(request.valorTotal());
        venda.setStatus(request.status());
        venda.setFormaPagamento(request.formaPagamento());
        venda.setObservacao(request.observacao());

        venda.getItens().clear();

        List<VendaItem> itens = request.itens().stream()
                .map(vendaMapper::toEntity)
                .toList();

        itens.forEach(item -> {
            item.setVenda(venda);
            venda.getItens().add(item);
        });
    }
}
