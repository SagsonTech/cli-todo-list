package com.mycompany.cli.todo.list.custom_exceptions;

public class ScreenMessageException extends AppException {
    public ScreenMessageException(String message, boolean isInternalException) {
        super(message, isInternalException);
    }
}
