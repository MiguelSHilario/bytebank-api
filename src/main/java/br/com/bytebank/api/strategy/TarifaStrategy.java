
package br.com.bytebank.api.strategy;

import java.math.BigDecimal;

public interface TarifaStrategy {

    BigDecimal calcularTarifa(BigDecimal valor);

}
