package com.mycompany.cli.todo.list.repository;

public class InterProcessMessage {
    public String message;
    public boolean success;
    public Object payload;
    
    public InterProcessMessage(String message, boolean success) {
        this.message = message;
        this.success = success;
        this.payload = null;
    }
    
    public InterProcessMessage(boolean success) {
        this.message = "";
        this.success = success;
        this.payload = null;
    }
    
    public InterProcessMessage(String message, boolean success, Object payload) {
        this.message = message;
        this.success = success;
        this.payload = payload;
    }
    
    public InterProcessMessage(boolean success, Object payload) {
        this.message = "";
        this.success = success;
        this.payload = payload;
    }
}
