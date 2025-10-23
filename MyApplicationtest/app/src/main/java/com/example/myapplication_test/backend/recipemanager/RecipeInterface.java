package com.example.myapplication_test.backend.recipemanager;


import java.util.HashMap;

public interface RecipeInterface {
    public int getId();

    public String getName();

    public HashMap<Integer, Integer> getIngredientsReference();
}
