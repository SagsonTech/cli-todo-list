package com.mycompany.cli.todo.list.custom_exceptions;

public class AppException extends Exception {
    protected boolean isInternalException;
    
    public AppException(String message, boolean isInternalException) {
        super(message);
        this.isInternalException = isInternalException;
    }
}
