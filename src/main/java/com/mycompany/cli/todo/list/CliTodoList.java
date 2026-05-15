package com.mycompany.cli.todo.list;

import com.mycompany.cli.todo.list.custom_exceptions.AppException;
import com.mycompany.cli.todo.list.enums.ScreenMessageEnum;
import com.mycompany.cli.todo.list.constants.AppConstants;
import com.mycompany.cli.todo.list.repository.CategoryManager;
import com.mycompany.cli.todo.list.repository.InterProcessMessage;
import com.mycompany.cli.todo.list.repository.Category;
import com.mycompany.cli.todo.list.repository.TodoListManager;
import com.mycompany.cli.todo.list.repository.TodoItem;

import java.util.Scanner;

public class CliTodoList {
    private static boolean isExiting = false;
    private static Scanner sc = new Scanner(System.in);
    public static CategoryManager categoryManager = new CategoryManager();
    public static TodoListManager todoListManager = new TodoListManager();
    private static InterProcessMessage result;
    
    public static void main(String[] args) {
        new AppConstants();
        categoryManager.addCategory("Default", "This is a default category");
        
        try {
            Utils.printMessage("CLI Based Todo List Management System", ScreenMessageEnum.TITLE);
            
            do {
                Utils.printMessage("Choose an option to continue", ScreenMessageEnum.INSTRUCTION);
                Utils.printOptionList(AppConstants.UI_OPTIONS);
                Utils.printMessage("Enter your option", ScreenMessageEnum.USER_INPUT);
                int userOption = sc.nextInt();
                sc.nextLine();
                
                switch(userOption) {
                    case 0:
                        isExiting = true;
                        Utils.printMessage("Logged Out Successfully.", ScreenMessageEnum.SUCCESS);
                        break;
                        
                    case 1:
                        Utils.printMessage(AppConstants.UI_OPTIONS.get(1), ScreenMessageEnum.TITLE);
                        
                        todoListManager.printTodoList();
                        break;
                        
                    case 2:
                        Utils.printMessage(AppConstants.UI_OPTIONS.get(2), ScreenMessageEnum.TITLE);
                        
                        Utils.printMessage("Enter Category name", ScreenMessageEnum.USER_INPUT);
                        String categoryTitle = sc.nextLine();
                        
                        try {
                            todoListManager.printTodosByCategory(categoryTitle);
                        } catch (AppException e) {
                            Utils.printMessage(e.getMessage(), ScreenMessageEnum.ERROR);
                        }
                        
                        break;
                        
                    case 3:
                        Utils.printMessage(AppConstants.UI_OPTIONS.get(3), ScreenMessageEnum.TITLE);
                        todoListManager.printTodosByStatus(false);
                        
                        break;
                        
                    case 4:
                        Utils.printMessage(AppConstants.UI_OPTIONS.get(4), ScreenMessageEnum.TITLE);
                        todoListManager.printTodosByStatus(true);
                        
                        break;
                        
                    case 5:
                        Utils.printMessage(AppConstants.UI_OPTIONS.get(5), ScreenMessageEnum.TITLE);
                        
                        Utils.printMessage("Enter todo", ScreenMessageEnum.USER_INPUT);
                        String todo = sc.nextLine();
                        Utils.printMessage("Enter the category name (none for no category)", ScreenMessageEnum.USER_INPUT);
                        categoryTitle = sc.nextLine();
                        
                        try {
                            result = todoListManager.addTodoItem(todo, categoryTitle);
                            String successMessage = result.message;
                            TodoItem newTodoItem = (TodoItem) result.payload;
                            
                            Utils.printMessage(successMessage + " - " + newTodoItem, ScreenMessageEnum.SUCCESS);
                        } catch (AppException e) {
                            Utils.printMessage(e.getMessage(), ScreenMessageEnum.ERROR);
                        }
                        
                        break;
                        
                    case 6:
                        Utils.printMessage(AppConstants.UI_OPTIONS.get(6), ScreenMessageEnum.TITLE);
                        
                        Utils.printMessage("Enter todo item ID", ScreenMessageEnum.USER_INPUT);
                        int todoItemId = sc.nextInt();
                        sc.nextLine();
                        
                        InterProcessMessage result = todoListManager.toggleTodoStatus(todoItemId);
                        Utils.printMessage(result.message, (result.success ? ScreenMessageEnum.SUCCESS : ScreenMessageEnum.ERROR));
                        
                        break;
                        
                    case 7:
                        Utils.printMessage(AppConstants.UI_OPTIONS.get(7), ScreenMessageEnum.TITLE);
                        
                        Utils.printMessage("Enter todo item ID", ScreenMessageEnum.USER_INPUT);
                        todoItemId = sc.nextInt();
                        sc.nextLine();
                        Utils.printMessage("Enter new todo", ScreenMessageEnum.USER_INPUT);
                        String newTodo = sc.nextLine();
                        
                        result = todoListManager.editTodo(todoItemId, newTodo);
                        Utils.printMessage(result.message, (result.success ? ScreenMessageEnum.SUCCESS : ScreenMessageEnum.ERROR));
                        
                        break;
                        
                    case 8:
                        Utils.printMessage(AppConstants.UI_OPTIONS.get(8), ScreenMessageEnum.TITLE);
                        
                        Utils.printMessage("Enter todo item ID", ScreenMessageEnum.USER_INPUT);
                        todoItemId = sc.nextInt();
                        sc.nextLine();
                        
                        result = todoListManager.deleteTodo(todoItemId);
                        Utils.printMessage(result.message, (result.success ? ScreenMessageEnum.SUCCESS : ScreenMessageEnum.ERROR));
                        
                        break;
                        
                    case 9:
                        Utils.printMessage(AppConstants.UI_OPTIONS.get(8), ScreenMessageEnum.TITLE);
                        
                        result = todoListManager.clearAllTodos();
                        Utils.printMessage(result.message, (result.success ? ScreenMessageEnum.SUCCESS : ScreenMessageEnum.ERROR));
                        
                        break;
                        
                    case 10:
                        Utils.printMessage(AppConstants.UI_OPTIONS.get(7), ScreenMessageEnum.TITLE);
                        
                        categoryManager.printAllCategories();
                        break;
                    default:
                        Utils.printMessage("Kindly enter a valid option.", ScreenMessageEnum.ERROR);
                        break;
                        
                    case 11:
                        Utils.printMessage(AppConstants.UI_OPTIONS.get(11), ScreenMessageEnum.TITLE);
                        
                        Utils.printMessage("Enter Category Title", ScreenMessageEnum.USER_INPUT);
                        categoryTitle = sc.nextLine();
                        Utils.printMessage("Enter Category Description", ScreenMessageEnum.USER_INPUT);
                        String categoryDesc = sc.nextLine();
                        
                        result = categoryManager.addCategory(categoryTitle, categoryDesc);
                        String successMessage = result.message;
                        Category newCategory = (Category) result.payload;
                        
                        Utils.printMessage(successMessage + " - " + newCategory, ScreenMessageEnum.SUCCESS);
                        break;
                }
                
                if (!isExiting) {
                    Utils.printMessage("Would you like to continue further ? [Y/N]", ScreenMessageEnum.USER_INPUT);
                    String continueAction = sc.next();
                    if (continueAction.toLowerCase().equals("n")) isExiting = true;
                }
                
            } while (!isExiting);
        } catch (AppException e) {
            System.out.println(e.getMessage());
        } finally {
            sc.close();
        }
    }
}
