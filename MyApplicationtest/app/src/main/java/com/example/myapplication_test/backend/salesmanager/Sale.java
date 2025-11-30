package com.example.myapplication_test.backend.salesmanager;

import android.content.Context;

import com.example.myapplication_test.backend.recipemanager.Recipe;
import com.example.myapplication_test.backend.recipemanager.RecipeManager;
import com.example.myapplication_test.backend.usermanager.UserManager;

import java.time.LocalDateTime;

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

    public void changeRecipe(Context context, Recipe recipe)
    {
        this.recipe_id = recipe.getId();
        this.recipe = recipe;
        SalesManager.modifySale(context, this, "recipe_id", recipe.getId());
    }

    public void changeRating(Context context, double n)
    {
        this.rating = n;
        SalesManager.modifySale(context, this, "rating", n);
    }

    public void changeComment(Context context, String n)
    {
        this.comment = n;
        SalesManager.modifySale(context, this, "comment", n);
    }


}
