
package br.com.bytebank.api.service;

import br.com.bytebank.api.dto.ContaRequestDTO;
import br.com.bytebank.api.dto.ContaResponseDTO;
import br.com.bytebank.api.model.Conta;
import br.com.bytebank.api.repository.ContaRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ContaCadastroService {

    private final ContaRepository repository;

    public ContaCadastroService(ContaRepository repository) {
        this.repository = repository;
    }

    public ContaResponseDTO criar(ContaRequestDTO dados) {
        validar(dados);

        Conta conta = new Conta(
                null,
                dados.titular(),
                dados.saldoInicial()
        );

        return converter(repository.save(conta));
    }

    public List<ContaResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::converter)
                .toList();
    }

    public ContaResponseDTO buscar(Long id) {
        return converter(encontrar(id));
    }

    public ContaResponseDTO atualizar(Long id, ContaRequestDTO dados) {
        validar(dados);

        Conta conta = encontrar(id);
        conta.setTitular(dados.titular());
        conta.setSaldo(dados.saldoInicial());

        return converter(repository.save(conta));
    }

    public void excluir(Long id) {
        Conta conta = encontrar(id);
        repository.delete(conta);
    }

    private Conta encontrar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Conta não encontrada"
                ));
    }

    private void validar(ContaRequestDTO dados) {
        if (dados == null
                || dados.titular() == null
                || dados.titular().isBlank()
                || dados.saldoInicial() == null
                || dados.saldoInicial().compareTo(BigDecimal.ZERO) < 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Dados da conta inválidos"
            );
        }
    }

    private ContaResponseDTO converter(Conta conta) {
        return new ContaResponseDTO(
                conta.getId(),
                conta.getTitular(),
                conta.getSaldo()
        );
    }
}
