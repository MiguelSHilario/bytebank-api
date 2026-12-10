
package br.com.bytebank.api.service;

import br.com.bytebank.api.dto.TransacaoResponseDTO;
import br.com.bytebank.api.model.Conta;
import br.com.bytebank.api.model.TipoTransacao;
import br.com.bytebank.api.model.Transacao;
import br.com.bytebank.api.repository.TransacaoRepository;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class TransacaoService {

    private final TransacaoRepository repository;

    public TransacaoService(TransacaoRepository repository) {
        this.repository = repository;
    }

    public void registrar(
            Conta conta,
            TipoTransacao tipo,
            BigDecimal valor,
            String descricao) {

        Transacao transacao = new Transacao(
                conta,
                tipo,
                valor,
                descricao
        );

        repository.save(transacao);
    }

    public List<TransacaoResponseDTO> listarPorConta(Long contaId) {

        return repository
                .findByContaIdOrderByDataHoraDesc(contaId)
                .stream()
                .map(transacao -> new TransacaoResponseDTO(
                        transacao.getId(),
                        transacao.getConta().getId(),
                        transacao.getTipo(),
                        transacao.getValor(),
                        transacao.getDataHora(),
                        transacao.getDescricao()
                ))
                .toList();
    }
}
