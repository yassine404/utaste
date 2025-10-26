package com.example.myapplication_test.backend.recipemanager;

import android.content.ContentValues;
import android.content.Context;
import android.util.Log;

import com.example.myapplication_test.backend.database.DBHandler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class IngredientManager {

    public static List<Ingredient> ingredients = new ArrayList<>();
    public static int new_id = 0;
    private IngredientManager() {} //ensures singleton logic

    public static Ingredient getIngredientById(int id)
    {
        for (Ingredient ingredient : ingredients)
        {
            if (ingredient.getId() == id)
            {
                return ingredient;
            }
        }
        return null;
    }

    public static Ingredient getIngredientByBarcode(String barcode)
    {
        for (Ingredient ingredient : ingredients)
        {
            if (ingredient.getBarcode().equals(barcode))
            {
                return ingredient;
            }
        }
        return null;
    }



    public static void loadIngredientsFromDB(Context context) {
        ingredients.clear();

        DBHandler db = DBHandler.getInstance(context);
        List<Ingredient> dbIngredients = db.getAllIngredients();

        ingredients.addAll(dbIngredients);

        for (Ingredient u : ingredients)
        {
            if(new_id < u.getId()) {new_id=u.getId();}
        }
        new_id++;

        Log.d("IngredientManager", "Ingredients loaded from DB: " + ingredients.size() + " with new id: "+new_id);
    }

    public static void addIngredient(Context context, String name, String barcode)
    {
        if( ingredients.isEmpty()) new_id=0;
        DBHandler db = DBHandler.getInstance(context);
        ingredients.add(new Ingredient(name, barcode));
        db.insert(DBHandler.INGREDIENTS, name, barcode);
        //new_id++;
        //db.close();
        Log.d("IngredientManager", "addIngredient called, ingredients size: " + ingredients.size());
    }

    public static void modifyIngredient(Context context, Ingredient ingredient, String what, String n)
    {
        DBHandler db = DBHandler.getInstance(context);
        ContentValues cnt = new ContentValues();

        cnt.put(what, n);
        db.getWritableDatabase().update(DBHandler.INGREDIENTS,
                cnt,
                "id = ?",
                new String[] {String.valueOf(ingredient.getId())});

        //db.close();
    }

    public static void deleteIngredient(Context context, Ingredient ingredient)
    {
        DBHandler db = DBHandler.getInstance(context);
        db.getWritableDatabase().delete(DBHandler.INGREDIENTS,
                "id = ?",
                new String[] {String.valueOf(ingredient.getId())});
        ingredients.removeIf(i -> i.getId() == ingredient.getId());
        //db.close();
        Log.d("IngredientManager", "deleteIngredient called, ingredients size: " + ingredients.size());
    }

    public static List<Ingredient> getAllIngredients()
    {
        Log.d("IngredientManager", "getAllIngredients called, ingredients size: " + ingredients.size());return ingredients;
    }
}
