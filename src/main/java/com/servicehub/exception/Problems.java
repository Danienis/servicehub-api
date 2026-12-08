package com.servicehub.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Fábrica de erros no formato ProblemDetail (RFC 9457, Content-Type application/problem+json).
 * type = urn:servicehub:problem:&lt;slug&gt; (ex.: unauthorized, forbidden, invalid-transition).
 * Para compatibilidade com clientes antigos, também inclui timestamp, error, message, path e details.
 */
public final class Problems {

    public static final String TYPE_PREFIX = "urn:servicehub:problem:";

    private Problems() {
    }

    public static ProblemDetail of(HttpStatus status, String slug, String message, String path, List<String> details) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, message);
        problem.setType(URI.create(TYPE_PREFIX + slug));
        problem.setTitle(status.getReasonPhrase());
        if (path != null) {
            try {
                problem.setInstance(URI.create(path));
            } catch (IllegalArgumentException ignored) {
                // caminho com caracteres inválidos para URI: segue sem "instance"
            }
        }
        problem.setProperty("timestamp", LocalDateTime.now().toString());
        problem.setProperty("error", status.getReasonPhrase());
        problem.setProperty("message", message);
        problem.setProperty("path", path);
        if (details != null) {
            problem.setProperty("details", details);
        }
        return problem;
    }

    public static ResponseEntity<ProblemDetail> response(HttpStatus status, String slug, String message,
                                                         String path, List<String> details) {
        return ResponseEntity.status(status)
                .contentType(MediaType.APPLICATION_PROBLEM_JSON)
                .body(of(status, slug, message, path, details));
    }
}
