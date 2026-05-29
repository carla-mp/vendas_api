package com.carla.vendasapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.carla.vendasapi.dto.request.VendaItemRequest;
import com.carla.vendasapi.dto.request.VendaRequest;
import com.carla.vendasapi.dto.response.VendaResponse;
import com.carla.vendasapi.entity.FormaPagamento;
import com.carla.vendasapi.entity.StatusVenda;
import com.carla.vendasapi.entity.Venda;
import com.carla.vendasapi.entity.VendaItem;
import com.carla.vendasapi.mapper.VendaMapper;
import com.carla.vendasapi.repository.VendaRepository;
import jakarta.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class VendaServiceTest {

    @Mock
    private VendaRepository vendaRepository;

    @Mock
    private VendaMapper vendaMapper;

    @InjectMocks
    private VendaService vendaService;

    @Test
    void deveCriarVendaQuandoIdForNulo() {
        VendaRequest request = criarRequest(null);
        VendaResponse response = criarResponse(null);

        configurarMapeamentoDosItens(request);
        when(vendaRepository.save(any(Venda.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(vendaMapper.toResponse(any(Venda.class))).thenReturn(response);

        ResultadoVenda resultado = vendaService.salvarOuAtualizar(request);

        assertTrue(resultado.criada());
        assertSame(response, resultado.venda());
        verify(vendaRepository, never()).findById(any());
        verify(vendaRepository).save(any(Venda.class));
    }

    @Test
    void deveAtualizarVendaQuandoIdForInformado() {
        Long vendaId = 1L;
        Venda vendaExistente = new Venda();
        VendaRequest request = criarRequest(vendaId);
        VendaResponse response = criarResponse(vendaId);

        configurarMapeamentoDosItens(request);
        when(vendaRepository.findById(vendaId)).thenReturn(Optional.of(vendaExistente));
        when(vendaRepository.save(vendaExistente)).thenReturn(vendaExistente);
        when(vendaMapper.toResponse(vendaExistente)).thenReturn(response);

        ResultadoVenda resultado = vendaService.salvarOuAtualizar(request);

        assertFalse(resultado.criada());
        assertSame(response, resultado.venda());
        assertEquals(request.cliente(), vendaExistente.getCliente());
        assertEquals(request.dataVenda(), vendaExistente.getDataVenda());
        assertEquals(request.valorTotal(), vendaExistente.getValorTotal());
        assertEquals(request.status(), vendaExistente.getStatus());
        assertEquals(request.formaPagamento(), vendaExistente.getFormaPagamento());
        assertEquals(request.observacao(), vendaExistente.getObservacao());
    }

    @Test
    void deveLancarEntityNotFoundExceptionQuandoIdInformadoNaoExistir() {
        Long vendaId = 999L;
        VendaRequest request = criarRequest(vendaId);

        when(vendaRepository.findById(vendaId)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> vendaService.salvarOuAtualizar(request));

        verify(vendaRepository, never()).save(any(Venda.class));
    }

    @Test
    void deveVincularTodosOsItensAVendaAntesDeSalvar() {
        VendaRequest request = criarRequest(null);
        VendaResponse response = criarResponse(null);

        configurarMapeamentoDosItens(request);
        when(vendaRepository.save(any(Venda.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(vendaMapper.toResponse(any(Venda.class))).thenReturn(response);

        vendaService.salvarOuAtualizar(request);

        ArgumentCaptor<Venda> vendaCaptor = ArgumentCaptor.forClass(Venda.class);
        verify(vendaRepository).save(vendaCaptor.capture());

        Venda vendaSalva = vendaCaptor.getValue();
        assertEquals(2, vendaSalva.getItens().size());
        vendaSalva.getItens().forEach(item -> assertSame(vendaSalva, item.getVenda()));
    }

    private void configurarMapeamentoDosItens(VendaRequest request) {
        request.itens().forEach(itemRequest -> when(vendaMapper.toEntity(itemRequest)).thenReturn(criarItem()));
    }

    private VendaRequest criarRequest(Long id) {
        return new VendaRequest(
                id,
                "Maria Silva",
                LocalDate.of(2026, 5, 28),
                BigDecimal.valueOf(150.00),
                StatusVenda.ABERTA,
                FormaPagamento.PIX,
                "Venda de teste",
                List.of(
                        new VendaItemRequest(
                                1L,
                                10L,
                                "Produto A",
                                2,
                                BigDecimal.valueOf(50.00),
                                BigDecimal.valueOf(100.00)
                        ),
                        new VendaItemRequest(
                                2L,
                                20L,
                                "Produto B",
                                1,
                                BigDecimal.valueOf(50.00),
                                BigDecimal.valueOf(50.00)
                        )
                )
        );
    }

    private VendaItem criarItem() {
        return VendaItem.builder()
                .produtoId(10L)
                .descricaoProduto("Produto")
                .quantidade(1)
                .valorUnitario(BigDecimal.TEN)
                .valorTotal(BigDecimal.TEN)
                .build();
    }

    private VendaResponse criarResponse(Long id) {
        return new VendaResponse(
                id,
                "Maria Silva",
                LocalDate.of(2026, 5, 28),
                BigDecimal.valueOf(150.00),
                StatusVenda.ABERTA,
                FormaPagamento.PIX,
                "Venda de teste",
                List.of()
        );
    }
}
