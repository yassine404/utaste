package com.example.myapplication_test.backend.salesmanager;


import android.content.ContentValues;
import android.content.Context;
import android.util.Log;

import com.example.myapplication_test.backend.database.DBHandler;
import com.example.myapplication_test.backend.recipemanager.Recipe;
import com.example.myapplication_test.backend.usermanager.Role;
import com.example.myapplication_test.backend.usermanager.User;
import com.example.myapplication_test.backend.usermanager.users.Admin;
import com.example.myapplication_test.backend.usermanager.users.Chef;
import com.example.myapplication_test.backend.usermanager.users.Waiter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SalesManager {

    public static List<Sale> sales = new ArrayList<>();
    public static int new_id = 0;
    private SalesManager() {} //ensures singleton logic



    public static void loadSalesFromDB(Context context) {
        sales.clear();

        DBHandler db = DBHandler.getInstance(context);
        List<Sale> dbSales = db.getAllSales();

        sales.addAll(dbSales);

        for (Sale s : sales)

        {
            if(new_id < s.getId()) {new_id=s.getId();}
        }
        new_id++;

        Log.d("SaleManager", "Sales loaded from DB: " + sales.size() + " with new id: "+new_id);
    }

    public static void addSale(Context context, int recipe_id, double rating, String comment)
    {
        if(sales.isEmpty()) new_id=0;
        DBHandler db = DBHandler.getInstance(context);
        sales.add(new Sale(recipe_id, rating, comment));
        db.insert(DBHandler.SALES, recipe_id, rating, comment);
        //new_id++;
        //db.close();
        Log.d("SaleManager", "addSale called, sales size: " + sales.size());
    }

    public static void modifySale(Context context, Sale sale, String what, int newRecipeId)
    {
        DBHandler db = DBHandler.getInstance(context);
        ContentValues cnt = new ContentValues();

        cnt.put(what, newRecipeId);

        db.getWritableDatabase().update(DBHandler.SALES,
                cnt,
                "id = ?",
                new String[] {String.valueOf(sale.getId())});

    }
    public static void modifySale(Context context, Sale sale, String what, double newRating)
    {
        DBHandler db = DBHandler.getInstance(context);
        ContentValues cnt = new ContentValues();

        cnt.put(what, newRating);

        db.getWritableDatabase().update(DBHandler.SALES,
                cnt,
                "id = ?",
                new String[] {String.valueOf(sale.getId())});
    }
    public static void modifySale(Context context, Sale sale, String what, String newComment)
    {
        DBHandler db = DBHandler.getInstance(context);
        ContentValues cnt = new ContentValues();

        cnt.put(what, newComment);

        db.getWritableDatabase().update(DBHandler.SALES,
                cnt,
                "id = ?",
                new String[] {String.valueOf(sale.getId())});
    }

    public static void deleteSale(Context context, Sale s)
    {
        DBHandler db = DBHandler.getInstance(context);
        db.getWritableDatabase().delete(DBHandler.SALES,
                "id = ?",
                new String[] {String.valueOf(s.getId())});
        sales.removeIf(sale -> sale.getId() == s.getId());
        //db.close();
        Log.d("SaleManager", "deleteSale called, sales size: " + sales.size());
    }

    public static Sale getSaleById(int id)
    {
        for (Sale s : sales)
        {
            if (s.getId() == id)
            {
                return s;
            }
        }
        return null;
    }

    public static List<Sale> getAllSales()
    {
        Log.d("SaleManager", "getAllSales called, sales size: " + sales.size());return sales;
    }

    public static Map<Recipe, double[]> getAllSoldRecipes() // Integer[<# sales>,<avg rating>]
    {
        Map<Recipe, double[]> recipes = new HashMap<>();
        for (Sale s : sales)
        {
            Recipe recipe = s.getRecipe();
            double[] ref = recipes.get(recipe);
            if (ref != null)
            {
                ref[0]++;
                ref[1] = ((ref[0]-1)*ref[1] + s.getRating())/ref[0];
            }
            else recipes.put(recipe, new double[]{1, s.getRating()});
        }
        return recipes;
    }


}
