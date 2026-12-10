package br.com.bytebank.api.strategy;

import br.com.bytebank.api.model.Conta;
import java.math.BigDecimal;

public interface OperacaoConta {

    void executar(Conta conta, BigDecimal valor);

}
