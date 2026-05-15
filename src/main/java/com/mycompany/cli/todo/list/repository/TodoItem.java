package com.mycompany.cli.todo.list.repository;

import com.mycompany.cli.todo.list.Utils;

public class TodoItem {
    private int todoItemId;
    private String todo;
    private Category category;
    private boolean isCompleted;
    
    public TodoItem(String todo, Category category) {
        this.todoItemId = this.generateTodoItemId();
        this.todo = todo;
        this.category = category;
        this.isCompleted = false;
    }
    
    public int getTodoItemId() {
        return this.todoItemId;
    }
    
    public String getTodo() {
        return this.todo;
    }
    
    public Category getCategory() {
        return this.category;
    }
    
    public boolean getIsCompleted() {
        return this.isCompleted;
    }
    
    public void setTodo(String todo) {
        this.todo = todo;
    }
    
    public void setCategory(Category category) {
        this.category = category;
    }
    
    public void setIsCompleted(boolean isCompleted) {
        this.isCompleted = isCompleted;
    }
    
    private int generateTodoItemId() {
        int generatedId = Utils.generateRandomId(10, 100);
        return generatedId;
    }
    
    @Override
    public String toString() {
        return this.todoItemId + " :: " + 
                this.todo + " :: " + 
                this.category.getCategoryTitle() + " :: " + 
                (this.isCompleted ? "Completed" : "Pending");
    }
}
