package com.mycompany.cli.todo.list.repository;

import com.mycompany.cli.todo.list.Utils;
import com.mycompany.cli.todo.list.CliTodoList;

public class Category {
    private int categoryId;
    private String categoryTitle;
    private String categoryDesc;
    
    public Category(String categoryTitle) {
        this.categoryId = this.generateCategoryId();
        this.categoryTitle = categoryTitle;
        this.categoryDesc = "";
    }
    
    public Category(String categoryTitle, String categoryDesc) {
        this.categoryId = this.generateCategoryId();
        this.categoryTitle = categoryTitle;
        this.categoryDesc = categoryDesc;
    }
    
    private int generateCategoryId() {
        int generatedId = Utils.generateRandomId(10, 40);
        InterProcessMessage IPM = CliTodoList.categoryManager.findCategory(generatedId);        
        while (IPM.success) generatedId = Utils.generateRandomId(10, 40);
        return generatedId;
    }
    
    public int getCategoryId() {
        return this.categoryId;
    }
    
    public String getCategoryTitle() {
        return this.categoryTitle;
    }
    
    public String getCategoryDesc() {
        return this.categoryDesc;
    }
    
    public void setCategoryTitle(String title) {
        this.categoryTitle = title;
    }
    
    public void setCategoryDesc(String desc) {
        this.categoryDesc = desc;
    }
    
    @Override
    public String toString() {
        return this.categoryId + " :: " + 
                this.categoryTitle + " :: " + 
                ((this.categoryDesc.isEmpty() || this.categoryDesc.isBlank()) ? "No Description" : this.categoryDesc);
    }
}
