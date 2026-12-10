
package br.com.bytebank.api.controller;

import br.com.bytebank.api.service.ContaService;
import br.com.bytebank.api.service.TarifaService;
import br.com.bytebank.api.service.TransferenciaService;

import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TesteBeansController {

    private final ApplicationContext context;

    public TesteBeansController(ApplicationContext context) {
        this.context = context;
    }

    @GetMapping("/api/teste-beans")
    public Map<String, String> testarBeans() {

        ContaService conta = context.getBean(ContaService.class);
        TarifaService tarifa = context.getBean(TarifaService.class);
        TransferenciaService transferencia =
                context.getBean(TransferenciaService.class);

        return Map.of(
                "ContaService", conta.getClass().getSimpleName(),
                "TarifaService", tarifa.getClass().getSimpleName(),
                "TransferenciaService",
                transferencia.getClass().getSimpleName()
        );
    }
}
