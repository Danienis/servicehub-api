package com.servicehub.exception;

/**
 * Transição de status inválida na máquina de estados da ordem (ex.: COMPLETED -> PENDING).
 * HTTP 409 com type urn:servicehub:problem:invalid-transition.
 */
public class InvalidTransitionException extends BusinessException {
    public InvalidTransitionException(String message) {
        super(message);
    }
}
