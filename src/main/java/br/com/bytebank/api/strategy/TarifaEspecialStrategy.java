
package br.com.bytebank.api.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class TarifaEspecialStrategy implements TarifaStrategy {

    @Override
    public BigDecimal calcularTarifa(BigDecimal valor) {

        return valor.multiply(new BigDecimal("0.01"));

    }
}
