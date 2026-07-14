package com.api.domain.exception;

public abstract class WeatherException extends RuntimeException {

    protected WeatherException(String message) {
        super(message);
    }

    protected WeatherException(String message, Throwable cause) {
        super(message, cause);
    }
}
