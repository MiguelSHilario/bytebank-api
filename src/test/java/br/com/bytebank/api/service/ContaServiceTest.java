
package br.com.bytebank.api.service;

import br.com.bytebank.api.model.Conta;
import br.com.bytebank.api.model.TipoTransacao;
import br.com.bytebank.api.repository.ContaRepository;
import br.com.bytebank.api.strategy.DepositoStrategy;
import br.com.bytebank.api.strategy.SaqueStrategy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ContaServiceTest {

    @Mock
    private ContaRepository repository;

    @Mock
    private DepositoStrategy depositoStrategy;

    @Mock
    private SaqueStrategy saqueStrategy;

    @Mock
    private TransacaoService transacaoService;

    @InjectMocks
    private ContaService contaService;

    @Test
    void deveDepositarEmUmaConta() {

        Conta conta = new Conta(
                1L,
                "Miguel",
                new BigDecimal("1000.00")
        );

        when(repository.findById(1L))
                .thenReturn(Optional.of(conta));

        doAnswer(invocation -> {
            conta.depositar(invocation.getArgument(1));
            return null;
        }).when(depositoStrategy)
                .executar(eq(conta), any(BigDecimal.class));

        Conta resultado = contaService.depositar(
                1L,
                new BigDecimal("200.00")
        );

        assertEquals(
                0,
                resultado.getSaldo().compareTo(new BigDecimal("1200.00"))
        );

        verify(repository).save(conta);

        verify(transacaoService).registrar(
                conta,
                TipoTransacao.DEPOSITO,
                new BigDecimal("200.00"),
                "Depósito em conta"
        );
    }

    @Test
    void deveSacarDeUmaConta() {

        Conta conta = new Conta(
                1L,
                "Miguel",
                new BigDecimal("1000.00")
        );

        when(repository.findById(1L))
                .thenReturn(Optional.of(conta));

        doAnswer(invocation -> {
            conta.sacar(invocation.getArgument(1));
            return null;
        }).when(saqueStrategy)
                .executar(eq(conta), any(BigDecimal.class));

        Conta resultado = contaService.sacar(
                1L,
                new BigDecimal("300.00")
        );

        assertEquals(
                0,
                resultado.getSaldo().compareTo(new BigDecimal("700.00"))
        );

        verify(repository).save(conta);

        verify(transacaoService).registrar(
                conta,
                TipoTransacao.SAQUE,
                new BigDecimal("300.00"),
                "Saque em conta"
        );
    }

    @Test
    void deveGerarErroQuandoContaNaoExistir() {

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                org.springframework.web.server.ResponseStatusException.class,
                () -> contaService.depositar(
                        99L,
                        new BigDecimal("100.00")
                )
        );

        verify(repository, never()).save(any());
        verifyNoInteractions(depositoStrategy, transacaoService);
    }
}
