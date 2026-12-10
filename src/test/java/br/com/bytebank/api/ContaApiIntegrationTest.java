package br.com.bytebank.api;

import br.com.bytebank.api.repository.ContaRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.math.BigDecimal;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class ContaApiIntegrationTest {

    @Autowired
    private RestTestClient restTestClient;

    @Autowired
    private ContaRepository repository;

    @Test
    void deveCriarEConsultarConta() {

        Map<String, Object> novaConta = Map.of(
                "titular", "Miguel",
                "saldoInicial", new BigDecimal("500.00")
        );

        Map resposta = restTestClient.post()
                .uri("/api/contas")
                .body(novaConta)
                .exchange()
                .expectStatus().is2xxSuccessful()
                .expectBody(Map.class)
                .returnResult()
                .getResponseBody();

        assertNotNull(resposta);

        Object id = resposta.get("id");

        assertNotNull(id);

        restTestClient.get()
                .uri("/api/contas/" + id)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.titular").isEqualTo("Miguel");
    }
}