package com.mycompany.cli.todo.list.repository;

import com.mycompany.cli.todo.list.CliTodoList;
import com.mycompany.cli.todo.list.custom_exceptions.CategoryNotFoundException;

import java.util.Map;
import java.util.HashMap;

public class TodoListManager {

    private Map<Integer, TodoItem> todoList;

    public TodoListManager() {
        this.todoList = new HashMap<Integer, TodoItem>();
    }

    public void printTodoList() {
        for (TodoItem todoItem : this.todoList.values()) {
            System.out.println(todoItem);
        }
    }

    public InterProcessMessage addTodoItem(String todo, String categoryTitle) throws CategoryNotFoundException {
        if (categoryTitle.equals("none")) {
            categoryTitle = "Default";
        }

        InterProcessMessage IPM = CliTodoList.categoryManager.findCategory(categoryTitle);
        if (!IPM.success) {
            throw new CategoryNotFoundException("Category " + categoryTitle + " was not found.", true);
        }

        Category searchedCategory = (Category) IPM.payload;
        TodoItem newTodoItem = new TodoItem(todo, searchedCategory);
        this.todoList.put(newTodoItem.getTodoItemId(), newTodoItem);

        IPM = new InterProcessMessage(
                "The todo item has been added successfully.",
                true,
                newTodoItem
        );

        return IPM;
    }

    public InterProcessMessage addTodoItem(String todo, int categoryId) throws CategoryNotFoundException {
        InterProcessMessage IPM = CliTodoList.categoryManager.findCategory(categoryId);
        if (!IPM.success) {
            throw new CategoryNotFoundException("Category with ID " + categoryId + " was not found.", true);
        }

        Category searchedCategory = (Category) IPM.payload;
        TodoItem newTodoItem = new TodoItem(todo, searchedCategory);
        this.todoList.put(newTodoItem.getTodoItemId(), newTodoItem);

        IPM = new InterProcessMessage(
                "The todo item has been added successfully.",
                true,
                newTodoItem
        );

        return IPM;
    }

    public void printTodosByCategory(String categoryTitle) throws CategoryNotFoundException {
        InterProcessMessage IPM = CliTodoList.categoryManager.findCategory(categoryTitle);
        if (!IPM.success) {
            throw new CategoryNotFoundException("Category " + categoryTitle + " was not found.", true);
        }

        Category searchedCategory = (Category) IPM.payload;
        this.todoList.values()
                .stream()
                .filter((TodoItem todoItem) -> todoItem.getCategory().getCategoryTitle().equals(searchedCategory.getCategoryTitle()))
                .forEach(System.out::println);
    }

    public void printTodosByStatus(boolean isCompleted) {
        this.todoList.values()
                .stream()
                .filter((TodoItem todoItem) -> todoItem.getIsCompleted() == isCompleted)
                .forEach(System.out::println);
    }

    public TodoItem findTodoItemById(int todoItemId) {
        return this.todoList.get(todoItemId);
    }

    public InterProcessMessage toggleTodoStatus(int todoItemId) {
        InterProcessMessage IPM;
        TodoItem todoItem = this.findTodoItemById(todoItemId);

        if (todoItem == null) {
            IPM = new InterProcessMessage(
                    "Todo not found",
                    false
            );
            return IPM;
        }

        todoItem.setIsCompleted(!todoItem.getIsCompleted());
        this.todoList.put(todoItemId, todoItem);

        IPM = new InterProcessMessage(
                "The todo status has been toggled to - " + (todoItem.getIsCompleted() ? "Completed" : "Pending"),
                true,
                todoItem
        );
        return IPM;
    }
    
    public InterProcessMessage editTodo(int todoItemId, String newTodo) {
        InterProcessMessage IPM;
        TodoItem todoItem = this.findTodoItemById(todoItemId);

        if (todoItem == null) {
            IPM = new InterProcessMessage(
                    "Todo not found",
                    false
            );
            return IPM;
        }
        
        todoItem.setTodo(newTodo);
        this.todoList.put(todoItemId, todoItem);
        IPM = new InterProcessMessage(
                "The todo has been updated to - " + todoItem.getTodo(),
                true,
                todoItem
        );
        return IPM;
    }
    
    public InterProcessMessage deleteTodo(int todoItemId) {
        InterProcessMessage IPM;
        TodoItem todoItem = this.findTodoItemById(todoItemId);

        if (todoItem == null) {
            IPM = new InterProcessMessage(
                    "Todo not found",
                    false
            );
            return IPM;
        }
        
        this.todoList.remove(todoItemId);
        IPM = new InterProcessMessage(
                "The todo has been removed",
                true
        );
        return IPM;
    }
    
    public InterProcessMessage clearAllTodos() {
        this.todoList.clear();
        return new InterProcessMessage("All todos have been cleared", true);
    }
}
