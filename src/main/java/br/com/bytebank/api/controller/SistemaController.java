package br.com.bytebank.api.controller;

import br.com.bytebank.api.config.ConfiguracaoAplicacao;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SistemaController {

    @GetMapping("/configuracao")
    public ConfiguracaoAplicacao obterConfiguracao() {

        return ConfiguracaoAplicacao.getInstance();
    }
}
