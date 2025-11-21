package com.example.myapplication_test.backend.salesmanager;

import com.example.myapplication_test.backend.recipemanager.Recipe;
import com.example.myapplication_test.backend.recipemanager.RecipeManager;

public class Sale {

    private final int id;

    private Recipe recipe;

    private int recipe_id;
    private double rating;
    private String comment;

    public Sale(int recipe_id, double rating, String comment)
    {
        this.recipe_id = recipe_id;
        this.rating = rating;
        this.comment = comment;

        this.recipe = RecipeManager.getRecipeById(recipe_id); // delete sale with specific recipe if recipe is deleted, or else this will return null
        this.id = ++SalesManager.new_id;
    }


    //loading from db constructor
    public Sale(int id, int recipe_id, double rating, String comment)
    {
        this.recipe_id = recipe_id;
        this.rating = rating;
        this.comment = comment;

        this.recipe = RecipeManager.getRecipeById(recipe_id); // delete sale with specific recipe if recipe is deleted, or else this will return null
        this.id = id;
    }


    public int getId() {return this.id;}
    public Recipe getRecipe() {return recipe;}
    public double getRating() {return rating;}
    public String getComment() {return comment;}


}
