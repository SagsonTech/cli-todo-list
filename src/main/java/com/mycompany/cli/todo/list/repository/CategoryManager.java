package com.mycompany.cli.todo.list.repository;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

public class CategoryManager {

    private Map<Integer, Category> categoryMap;

    public CategoryManager() {
        this.categoryMap = new HashMap<Integer, Category>();
    }

    public void printAllCategories() {
        for (Category category : this.categoryMap.values()) {
            System.out.println(category);
        }
    }

    public InterProcessMessage addCategory(String categoryTitle) {
        Category newCategory = new Category(categoryTitle.trim().toUpperCase());
        this.categoryMap.put(newCategory.getCategoryId(), newCategory);

        InterProcessMessage IPM = new InterProcessMessage(
                "Category has been added successfully",
                true,
                newCategory
        );
        return IPM;
    }

    public InterProcessMessage addCategory(String categoryTitle, String categoryDesc) {
        Category newCategory = new Category(categoryTitle.trim().toUpperCase(), categoryDesc.trim());
        this.categoryMap.put(newCategory.getCategoryId(), newCategory);

        InterProcessMessage IPM = new InterProcessMessage(
                "Category has been added successfully",
                true,
                newCategory
        );
        return IPM;
    }

    public InterProcessMessage findCategory(int categoryId) {
        Category category = this.categoryMap.get(categoryId);

        InterProcessMessage IPM = new InterProcessMessage(
                category != null,
                category
        );
        return IPM;
    }

    public InterProcessMessage findCategory(String categoryTitle) {
        InterProcessMessage IPM = null;

        for (Entry<Integer, Category> entry : this.categoryMap.entrySet()) {
            Category currentCategory = entry.getValue();
            if (currentCategory.getCategoryTitle().equals(categoryTitle.toUpperCase())) {
                IPM = new InterProcessMessage(
                        true,
                        currentCategory
                );
                break;
            }
        }

        if (IPM != null) {
            return IPM;
        }
        IPM = new InterProcessMessage(
                false,
                null
        );
        
        return IPM;
    }
}
