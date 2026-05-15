package com.mycompany.cli.todo.list.constants;

import java.util.List;
import java.util.ArrayList;

public final class AppConstants {
    public static final List<String> UI_OPTIONS = new ArrayList<String>();
    
    public AppConstants() {
        UI_OPTIONS.add("Logout");
        UI_OPTIONS.add("View Todo List");
        UI_OPTIONS.add("View Todos By Category");
        UI_OPTIONS.add("View Pending Todos");
        UI_OPTIONS.add("View Completed Todos");
        UI_OPTIONS.add("Add A New Todo");
        UI_OPTIONS.add("Toggle Status of a Todo");
        UI_OPTIONS.add("Edit Todo");
        UI_OPTIONS.add("Delete A Todo");
        UI_OPTIONS.add("Clear All Todos");
        UI_OPTIONS.add("View All Categories");
        UI_OPTIONS.add("Add A New Category");
    }
}
