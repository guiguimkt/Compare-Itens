package br.com.docarmoguisantos.compareitens.config.exception;

import org.springframework.http.HttpStatusCode;

import java.util.List;

public record ApiErrorResponse(
        HttpStatusCode httpStatus,
        List<String> errors
) {
}
