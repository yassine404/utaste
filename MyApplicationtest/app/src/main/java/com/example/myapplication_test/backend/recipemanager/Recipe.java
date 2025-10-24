package com.example.myapplication_test.backend.recipemanager;

import android.content.Context;

import java.util.Map;
import java.util.HashMap;

public class Recipe implements RecipeInterface{
    private int id;
    private String name;
    private final HashMap<Integer, Integer> ingredients;
    private String image;

    //creating constructor
    public Recipe(String name, HashMap<Integer, Integer> ingredients, String image)
    {
        this.name = name;
        this.ingredients = ingredients;
        this.image = image;
        this.id = ++RecipeManager.new_id;
    }

    //loading from db constructor
    public Recipe(int id, String name, HashMap<Integer, Integer> ingredients, String image)
    {
        this.id = id;
        this.name = name;
        this.ingredients = ingredients;
        this.image = image;
    }

    @Override
    public int getId() {return this.id;}

    @Override
    public String getName() {return this.name;}

    @Override
    public HashMap<Integer, Integer> getIngredientsReference() {return this.ingredients;}

    public void changeName(Context context, String n)
    {
        this.name = n;
        RecipeManager.modifyRecipe(context, this, "name", n);
    }

    public void addIngredient(Context context, int ingredient_id, int quantity)
    {
        ingredients.put(ingredient_id, quantity);
        RecipeManager.modifyRecipe(context, this, "ingredients", this.getIngredientsReference().toString());
    }

    public void modifyIngredientQuantity(Context context, int ingredient_id, int quantity)
    {
        ingredients.replace(ingredient_id, quantity);
        RecipeManager.modifyRecipe(context, this, "ingredients", this.getIngredientsReference().toString());
    }

    public void removeIngredient(Context context, int ingredient_id)
    {
        ingredients.remove(ingredient_id);
        RecipeManager.modifyRecipe(context, this, "ingredients", this.getIngredientsReference().toString());
    }

    public void changeImage(Context context, String n)
    {
        this.image = n;
        RecipeManager.modifyRecipe(context, this, "image", n);
    }
}
