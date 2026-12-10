package br.com.bytebank.api.Exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> tratarErroDeArgumento(
            IllegalArgumentException exception,
            HttpServletRequest request) {

        return criarResposta(
                HttpStatus.BAD_REQUEST,
                exception.getMessage(),
                request
        );
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> tratarErroDeStatus(
            ResponseStatusException exception,
            HttpServletRequest request) {

        return criarResposta(
                HttpStatus.valueOf(exception.getStatusCode().value()),
                exception.getReason() != null
                        ? exception.getReason()
                        : "Requisição não processada",
                request
        );
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> tratarErroDeIntegridade(
            DataIntegrityViolationException exception,
            HttpServletRequest request) {

        return criarResposta(
                HttpStatus.CONFLICT,
                "Operação não permitida devido a uma restrição do banco de dados.",
                request
        );
    }

    private ResponseEntity<Map<String, Object>> criarResposta(
            HttpStatus status,
            String mensagem,
            HttpServletRequest request) {

        Map<String, Object> resposta = Map.of(
                "timestamp", LocalDateTime.now().toString(),
                "status", status.value(),
                "erro", status.getReasonPhrase(),
                "mensagem", mensagem,
                "caminho", request.getRequestURI()
        );

        return ResponseEntity.status(status).body(resposta);
    }
}