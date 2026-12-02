package com.example.eventos.exception;

import org.springframework.http.HttpStatus;

/** Erro de negócio que carrega o status HTTP que a API deve devolver. */
public class ApiException extends RuntimeException {

    private final HttpStatus status;

    public ApiException(HttpStatus status, String mensagem) {
        super(mensagem);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
