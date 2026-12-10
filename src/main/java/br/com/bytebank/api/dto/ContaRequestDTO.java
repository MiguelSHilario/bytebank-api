
package br.com.bytebank.api.dto;

import java.math.BigDecimal;

public record ContaRequestDTO(
        String titular,
        BigDecimal saldoInicial
) {
}
