package com.example.myapplication_test.backend.recipemanager;

import android.content.ContentValues;
import android.content.Context;
import android.util.Log;

import com.example.myapplication_test.backend.database.DBHandler;
import com.example.myapplication_test.backend.salesmanager.Sale;
import com.example.myapplication_test.backend.salesmanager.SalesManager;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class RecipeManager {
    public static List<Recipe> recipes = new ArrayList<>();
    public static int new_id = 0;
    private RecipeManager() {} //ensures singleton logic

    public static void loadRecipesFromDB(Context context) {
        recipes.clear();

        DBHandler db = DBHandler.getInstance(context);
        List<Recipe> dbRecipes = db.getAllRecipes();

        recipes.addAll(dbRecipes);

        for (Recipe u : recipes)
        {
            if(new_id < u.getId()) {new_id=u.getId();}
        }
        new_id++;

        Log.d("RecipeManager", "Recipes loaded from DB: " + recipes.size() + " with new id: "+new_id);
    }

    public static void addRecipe(Context context, String name, HashMap<Integer, Integer> ingredients, String image,  String description)
    {
        if(recipes.isEmpty()) new_id = 0;
        DBHandler db = DBHandler.getInstance(context);
        recipes.add(new Recipe(name, ingredients, image, description));
        db.insert(DBHandler.RECIPES, name, ingredients, image, description);
        //new_id++;
        //db.close();
        Log.d("RecipeManager", "addRecipe called, recipes size: " + recipes.size());
    }

    public static void modifyRecipe(Context context, Recipe recipe, String what, String n)
    {
        DBHandler db = DBHandler.getInstance(context);
        ContentValues cnt = new ContentValues();

        cnt.put(what, n);
        db.getWritableDatabase().update(DBHandler.RECIPES,
                cnt,
                "id = ?",
                new String[] {String.valueOf(recipe.getId())});

        //db.close();
    }

    public static void deleteRecipe(Context context, Recipe recipe) // also deletes all sales of recipe
    {
        DBHandler db = DBHandler.getInstance(context);
        db.getWritableDatabase().delete(DBHandler.RECIPES,
                "id = ?",
                new String[] {String.valueOf(recipe.getId())});
        recipes.removeIf(r -> r.getId() == recipe.getId());

        List<Sale> sales = new ArrayList<>(SalesManager.getAllSales());
        List<Sale> toDelete = new ArrayList<>();

        for (Sale sale : sales) {
            if (sale.getRecipe().getId() == recipe.getId()) {
                toDelete.add(sale);
            }
        }

        for (Sale sale : toDelete) {
            SalesManager.deleteSale(context, sale);
        }
        //db.close();
        Log.d("RecipeManager", "deleteRecipe called, recipes size: " + recipes.size());
    }

    public static Recipe getRecipeById(int id)
    {
        for (Recipe recipe : recipes)
        {
            if (recipe.getId() == id)
            {
                return recipe;
            }
        }
        return null;
    }

    public static List<Recipe> getAllRecipes()
    {
        Log.d("RecipeManager", "getAllRecipes called, recipes size: " + recipes.size());return recipes;
    }


    public static double[] getBilanOfRecipe(int recipe_id) {
        double[] bilan = new double[5];

        Recipe recipe = RecipeManager.getRecipeById(recipe_id);
        if (recipe == null) return bilan;
        HashMap<Integer, Integer> ingredients_ref = recipe.getIngredientsReference();


        for (int id : recipe.getIngredientsReference().keySet()) {
            Ingredient ingredient = IngredientManager.getIngredientById(id);
            double[] currentIngredientBilan = ingredient.getNutritionalFacts();
            for (int j = 0; j < 5; j++) {
                bilan[j] += currentIngredientBilan[j] * (((double) ingredients_ref.get(id)) / 100) * currentIngredientBilan[5] / 100;
                //Log.d("eeeeeeeééeee", currentIngredientBilan[j] + " and "+ ingredients_ref.get(id)/100);
            }
        }
        return bilan;
    }
    public static boolean isIngredientUsed(int ingredientId) {
        for (Recipe recipe : recipes) {
            HashMap<Integer, Integer> ingredientMap = recipe.getIngredientsReference();
            if (ingredientMap != null && ingredientMap.containsKey(ingredientId)) {
                return true; // L'ingrédient est utilisé dans cette recette
            }
        }
        return false; // L'ingrédient n'est dans aucune recette
    }

}
