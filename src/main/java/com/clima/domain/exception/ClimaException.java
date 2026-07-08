package com.clima.domain.exception;

public abstract class ClimaException extends RuntimeException {

    protected ClimaException(String mensaje) {
        super(mensaje);
    }

    protected ClimaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
