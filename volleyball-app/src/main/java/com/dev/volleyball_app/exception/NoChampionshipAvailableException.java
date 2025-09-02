package com.dev.volleyball_app.exception;

import com.dev.volleyball_app.exception.type.ExceptionType;
import lombok.Getter;

public class NoChampionshipAvailableException extends RuntimeException {
    @Getter
    private final ExceptionType exceptionType;

    public NoChampionshipAvailableException(ExceptionType exceptionType) {
        super(exceptionType.getMessage());
        this.exceptionType = exceptionType;
    }

    public static NoChampionshipAvailableException of(ExceptionType exceptionType) {
        return new NoChampionshipAvailableException(exceptionType);
    }
}
