
package br.com.bytebank.api.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ContaTest {

    @Test
    void deveDepositarCorretamente() {

        Conta conta = new Conta(
                1L,
                "Miguel",
                new BigDecimal("1000.00")
        );

        conta.depositar(new BigDecimal("200.00"));

        assertEquals(
                0,
                conta.getSaldo().compareTo(new BigDecimal("1200.00"))
        );
    }

    @Test
    void deveSacarCorretamente() {

        Conta conta = new Conta(
                1L,
                "Miguel",
                new BigDecimal("1000.00")
        );

        conta.sacar(new BigDecimal("300.00"));

        assertEquals(
                0,
                conta.getSaldo().compareTo(new BigDecimal("700.00"))
        );
    }

    @Test
    void naoDevePermitirSaqueAcimaDoSaldo() {

        Conta conta = new Conta(
                1L,
                "Miguel",
                new BigDecimal("100.00")
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> conta.sacar(new BigDecimal("200.00"))
        );
    }

    @Test
    void naoDevePermitirDepositoInvalido() {

        Conta conta = new Conta(
                1L,
                "Miguel",
                new BigDecimal("1000.00")
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> conta.depositar(BigDecimal.ZERO)
        );
    }

    @Test
    void naoDevePermitirSaqueInvalido() {

        Conta conta = new Conta(
                1L,
                "Miguel",
                new BigDecimal("1000.00")
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> conta.sacar(BigDecimal.ZERO)
        );
    }
}
