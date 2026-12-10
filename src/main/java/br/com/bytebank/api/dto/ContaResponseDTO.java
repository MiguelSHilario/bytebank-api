package br.com.bytebank.api.dto;

import java.math.BigDecimal;

public record ContaResponseDTO(
        Long id,
        String titular,
        BigDecimal saldo
) {
}
