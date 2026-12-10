
package br.com.bytebank.api.service;

import br.com.bytebank.api.strategy.TarifaPadraoStrategy;
import br.com.bytebank.api.strategy.TarifaEspecialStrategy;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class TarifaService {

    private final TarifaPadraoStrategy tarifaPadrao;
    private final TarifaEspecialStrategy tarifaEspecial;

    public TarifaService(
            TarifaPadraoStrategy tarifaPadrao,
            TarifaEspecialStrategy tarifaEspecial) {

        this.tarifaPadrao = tarifaPadrao;
        this.tarifaEspecial = tarifaEspecial;
    }

    public BigDecimal calcular(BigDecimal valor, String tipo) {

        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor invalido");
        }

        return switch (tipo.toLowerCase()) {
            case "padrao" -> tarifaPadrao.calcularTarifa(valor);
            case "especial" -> tarifaEspecial.calcularTarifa(valor);
            default -> throw new IllegalArgumentException(
                    "Tipo de tarifa desconhecido"
            );
        };
    }
}
