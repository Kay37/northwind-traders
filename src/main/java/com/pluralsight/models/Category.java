package com.pluralsight.models;

public class Category {

    private int CategoryId;
    private String categoryName;

    public Category(int categoryId, String categoryName) {
        CategoryId = categoryId;
        this.categoryName = categoryName;
    }

    public int getCategoryId() {
        return CategoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    @Override
    public String toString() {
        return String.format("%-4d  %s", categoryId, categoryName);
    }
}
