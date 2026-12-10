package br.com.bytebank.api.strategy;

import br.com.bytebank.api.model.Conta;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DepositoStrategy implements OperacaoConta {

    @Override
    public void executar(Conta conta, BigDecimal valor) {

        if (conta == null) {
            throw new IllegalArgumentException("Conta invalida");
        }

        conta.depositar(valor);
    }
}
