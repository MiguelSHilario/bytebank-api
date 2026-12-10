
package br.com.bytebank.api.controller;

import br.com.bytebank.api.dto.ContaRequestDTO;
import br.com.bytebank.api.dto.ContaResponseDTO;
import br.com.bytebank.api.dto.TransacaoResponseDTO;

import br.com.bytebank.api.model.Conta;

import br.com.bytebank.api.service.ContaService;
import br.com.bytebank.api.service.TarifaService;
import br.com.bytebank.api.service.TransferenciaService;
import br.com.bytebank.api.service.ContaCadastroService;
import br.com.bytebank.api.service.TransacaoService;

import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/contas")
public class ContaController {

    private final ContaService contaService;
    private final TarifaService tarifaService;
    private final TransferenciaService transferenciaService;
    private final ContaCadastroService cadastroService;
    private final TransacaoService transacaoService;

    public ContaController(
            ContaService contaService,
            TarifaService tarifaService,
            TransferenciaService transferenciaService,
            ContaCadastroService cadastroService,
            TransacaoService transacaoService) {

        this.contaService = contaService;
        this.tarifaService = tarifaService;
        this.transferenciaService = transferenciaService;
        this.cadastroService = cadastroService;
        this.transacaoService = transacaoService;
    }

    // =========================
    // CRUD DE CONTAS
    // =========================

    @PostMapping
    public ContaResponseDTO criar(
            @RequestBody ContaRequestDTO dados) {

        return cadastroService.criar(dados);
    }

    @GetMapping
    public List<ContaResponseDTO> listar() {
        return cadastroService.listar();
    }

    @GetMapping("/{id}")
    public ContaResponseDTO buscar(
            @PathVariable Long id) {

        return cadastroService.buscar(id);
    }

    @PutMapping("/{id}")
    public ContaResponseDTO atualizar(
            @PathVariable Long id,
            @RequestBody ContaRequestDTO dados) {

        return cadastroService.atualizar(id, dados);
    }

    @DeleteMapping("/{id}")
    public void excluir(
            @PathVariable Long id) {

        cadastroService.excluir(id);
    }

    // =========================
    // DEPÓSITO
    // =========================

    @PostMapping("/{id}/depositar")
    public Conta depositar(
            @PathVariable Long id,
            @RequestParam BigDecimal valor) {

        return contaService.depositar(id, valor);
    }

    // =========================
    // SAQUE
    // =========================

    @PostMapping("/{id}/sacar")
    public Conta sacar(
            @PathVariable Long id,
            @RequestParam BigDecimal valor) {

        return contaService.sacar(id, valor);
    }

    // =========================
    // TARIFAS
    // =========================

    @GetMapping("/tarifa")
    public BigDecimal calcularTarifa(
            @RequestParam BigDecimal valor,
            @RequestParam String tipo) {

        return tarifaService.calcular(valor, tipo);
    }

    // =========================
    // TRANSFERÊNCIA
    // =========================

    @PostMapping("/transferir")
    public void transferir(
            @RequestParam Long origemId,
            @RequestParam Long destinoId,
            @RequestParam BigDecimal valor,
            @RequestParam String tipoTarifa) {

        transferenciaService.transferir(
                origemId,
                destinoId,
                valor,
                tipoTarifa
        );
    }

    // =========================
    // HISTÓRICO DE TRANSAÇÕES
    // =========================

    @GetMapping("/{id}/transacoes")
    public List<TransacaoResponseDTO> listarTransacoes(
            @PathVariable Long id) {

        return transacaoService.listarPorConta(id);
    }
}
