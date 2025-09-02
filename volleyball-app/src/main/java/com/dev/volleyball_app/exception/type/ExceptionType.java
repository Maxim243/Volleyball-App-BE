package com.dev.volleyball_app.exception.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum ExceptionType {

    NO_AVAILABLE_CHAMPIONSHIPS_FOUND("No available championships found", 404);

    final String message;

    final int statusCode;

}
