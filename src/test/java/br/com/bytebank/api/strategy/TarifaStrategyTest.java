package br.com.bytebank.api.strategy;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TarifaStrategyTest {

    @Test
    void deveCalcularTarifaPadraoDeDoisPorCento() {

        TarifaPadraoStrategy estrategia = new TarifaPadraoStrategy();

        BigDecimal resultado = estrategia.calcularTarifa(
                new BigDecimal("100.00")
        );

        assertEquals(
                0,
                resultado.compareTo(new BigDecimal("2.00"))
        );
    }

    @Test
    void deveCalcularTarifaEspecialDeUmPorCento() {

        TarifaEspecialStrategy estrategia = new TarifaEspecialStrategy();

        BigDecimal resultado = estrategia.calcularTarifa(
                new BigDecimal("100.00")
        );

        assertEquals(
                0,
                resultado.compareTo(new BigDecimal("1.00"))
        );
    }
}
