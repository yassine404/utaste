package com.example.myapplication_test.backend.recipemanager;

import android.content.Context;

import java.util.Map;
import java.util.HashMap;

public class Recipe implements RecipeInterface {
    private int id;
    private String name;
    private String description; // AJOUT : champ description
    private final HashMap<Integer, Integer> ingredients;
    private String image;

    // Creating constructor
    public Recipe(String name, HashMap<Integer, Integer> ingredients, String image, String description) {
        this.name = name;
        this.description = description;
        this.ingredients = ingredients;
        this.image = image;
        id = ++RecipeManager.new_id;
    }

    // Loading from db constructor
    public Recipe(int id, String name, HashMap<Integer, Integer> ingredients, String image, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.ingredients = ingredients;
        this.image = image;
    }

    @Override
    public int getId() {
        return this.id;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public HashMap<Integer, Integer> getIngredientsReference() {
        return this.ingredients;
    }

    // Getter pour l'image
    public String getImage() {
        return this.image;
    }

    // AJOUT : Getter pour la description
    public String getDescription() {
        return this.description;
    }

    public void changeName(Context context, String n) {
        this.name = n;
        RecipeManager.modifyRecipe(context, this, "name", n);
    }


    public void changeDescription(Context context, String desc) {
        this.description = desc;
        RecipeManager.modifyRecipe(context, this, "description", desc);
    }

    public void addIngredient(Context context, int ingredient_id, int quantity) {
        ingredients.put(ingredient_id, quantity);
        RecipeManager.modifyRecipe(context, this, "ingredients_and_quantity", this.getIngredientsReference().toString());
    }

    public void modifyIngredientQuantity(Context context, int ingredient_id, int quantity) {
        ingredients.replace(ingredient_id, quantity);
        RecipeManager.modifyRecipe(context, this, "ingredients_and_quantity", this.getIngredientsReference().toString());
    }

    public void removeIngredient(Context context, int ingredient_id) {
        ingredients.remove(ingredient_id);
        RecipeManager.modifyRecipe(context, this, "ingredients_and_quantity", this.getIngredientsReference().toString());
    }

    public void changeImage(Context context, String n) {
        this.image = n;
        RecipeManager.modifyRecipe(context, this, "image", n);
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Recipe)) return false;
        Recipe other = (Recipe) o;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
