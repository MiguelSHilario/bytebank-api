
package br.com.bytebank.api.service;

import br.com.bytebank.api.model.Conta;
import br.com.bytebank.api.model.TipoTransacao;
import br.com.bytebank.api.repository.ContaRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import br.com.bytebank.api.strategy.DepositoStrategy;
import br.com.bytebank.api.strategy.SaqueStrategy;

import java.math.BigDecimal;

@Service
public class ContaService {

    private final ContaRepository repository;
    private final DepositoStrategy depositoStrategy;
    private final SaqueStrategy saqueStrategy;
    private final TransacaoService transacaoService;

    public ContaService(
            ContaRepository repository,
            DepositoStrategy depositoStrategy,
            SaqueStrategy saqueStrategy,
            TransacaoService transacaoService) {

        this.repository = repository;
        this.depositoStrategy = depositoStrategy;
        this.saqueStrategy = saqueStrategy;
        this.transacaoService = transacaoService;
    }

    @Transactional
    public Conta depositar(Long id, BigDecimal valor) {
        return depositar(id, valor, TipoTransacao.DEPOSITO,
                "Depósito em conta");
    }

    @Transactional
    public Conta sacar(Long id, BigDecimal valor) {
        return sacar(id, valor, TipoTransacao.SAQUE,
                "Saque em conta");
    }

    @Transactional
    public Conta depositarTransferencia(Long id, BigDecimal valor) {
        return depositar(id, valor,
                TipoTransacao.TRANSFERENCIA_RECEBIDA,
                "Transferência recebida");
    }

    @Transactional
    public Conta sacarTransferencia(Long id, BigDecimal valor) {
        return sacar(id, valor,
                TipoTransacao.TRANSFERENCIA_ENVIADA,
                "Transferência enviada");
    }

    private Conta depositar(
            Long id,
            BigDecimal valor,
            TipoTransacao tipo,
            String descricao) {

        Conta conta = buscarConta(id);

        depositoStrategy.executar(conta, valor);

        repository.save(conta);

        transacaoService.registrar(
                conta, tipo, valor, descricao
        );

        return conta;
    }

    private Conta sacar(
            Long id,
            BigDecimal valor,
            TipoTransacao tipo,
            String descricao) {

        Conta conta = buscarConta(id);

        saqueStrategy.executar(conta, valor);

        repository.save(conta);

        transacaoService.registrar(
                conta, tipo, valor, descricao
        );

        return conta;
    }

    private Conta buscarConta(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Conta não encontrada"
                ));
    }
}
