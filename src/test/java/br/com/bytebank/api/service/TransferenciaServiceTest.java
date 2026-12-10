package br.com.bytebank.api.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransferenciaServiceTest {

    @Mock
    private ContaService contaService;

    @Mock
    private TarifaService tarifaService;

    @InjectMocks
    private TransferenciaService transferenciaService;

    @Test
    void deveRealizarTransferenciaComTarifa() {
        when(tarifaService.calcular(
                new BigDecimal("100.00"), "PADRAO"
        )).thenReturn(new BigDecimal("2.00"));

        transferenciaService.transferir(
                1L, 2L, new BigDecimal("100.00"), "PADRAO"
        );

        verify(contaService).sacarTransferencia(
                1L, new BigDecimal("102.00")
        );

        verify(contaService).depositarTransferencia(
                2L, new BigDecimal("100.00")
        );
    }

    @Test
    void naoDeveTransferirParaAMesmaConta() {
        assertThrows(IllegalArgumentException.class, () ->
                transferenciaService.transferir(
                        1L, 1L, new BigDecimal("100.00"), "PADRAO"
                )
        );

        verifyNoInteractions(contaService, tarifaService);
    }

    @Test
    void naoDeveTransferirValorZero() {
        assertThrows(IllegalArgumentException.class, () ->
                transferenciaService.transferir(
                        1L, 2L, BigDecimal.ZERO, "PADRAO"
                )
        );

        verifyNoInteractions(contaService, tarifaService);
    }

    @Test
    void naoDeveTransferirValorNegativo() {
        assertThrows(IllegalArgumentException.class, () ->
                transferenciaService.transferir(
                        1L, 2L, new BigDecimal("-50.00"), "PADRAO"
                )
        );

        verifyNoInteractions(contaService, tarifaService);
    }
}