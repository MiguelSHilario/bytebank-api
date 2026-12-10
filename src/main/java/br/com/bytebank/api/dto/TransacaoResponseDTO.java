
package br.com.bytebank.api.dto;

import br.com.bytebank.api.model.TipoTransacao;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoResponseDTO(
        Long id,
        Long contaId,
        TipoTransacao tipo,
        BigDecimal valor,
        LocalDateTime dataHora,
        String descricao
) {
}
