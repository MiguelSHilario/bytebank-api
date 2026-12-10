
package br.com.bytebank.api.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class TransferenciaService {

    private final ContaService contaService;
    private final TarifaService tarifaService;

    public TransferenciaService(
            ContaService contaService,
            TarifaService tarifaService) {

        this.contaService = contaService;
        this.tarifaService = tarifaService;
    }

    @Transactional
    public void transferir(
            Long origemId,
            Long destinoId,
            BigDecimal valor,
            String tipoTarifa) {

        if (origemId == null || destinoId == null) {
            throw new IllegalArgumentException("Conta invalida");
        }

        if (origemId.equals(destinoId)) {
            throw new IllegalArgumentException(
                    "As contas devem ser diferentes"
            );
        }

        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Valor de transferencia invalido"
            );
        }

        BigDecimal tarifa = tarifaService.calcular(valor, tipoTarifa);
        BigDecimal total = valor.add(tarifa);

        contaService.sacarTransferencia(origemId, total);
        contaService.depositarTransferencia(destinoId, valor);
    }
}
