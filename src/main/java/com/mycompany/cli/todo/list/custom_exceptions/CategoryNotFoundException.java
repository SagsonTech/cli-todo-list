package com.mycompany.cli.todo.list.custom_exceptions;

public class CategoryNotFoundException extends AppException {
    public CategoryNotFoundException(String message, boolean isInternalException) {
        super(message.isEmpty() ? "Category not found" : message, isInternalException);
    }
}
