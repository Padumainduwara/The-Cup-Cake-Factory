package com.example.myapplication.Adapter;

public class CategoryClass {

    private String CategoryId;

    private String CategoryName;

    public CategoryClass(String categoryId, String categoryName) {
        CategoryId = categoryId;
        CategoryName = categoryName;
    }
    public CategoryClass() {
    }

    public String getCategoryId() {
        return CategoryId;
    }

    public void setCategoryId(String categoryId) {
        CategoryId = categoryId;
    }

    public String getCategoryName() {
        return CategoryName;
    }

    public void setCategoryName(String categoryName) {
        CategoryName = categoryName;
    }
}

