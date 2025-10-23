package com.example.myapplication_test.backend.recipemanager;

import android.content.Context;

public interface IngredientInterface {
    public int getId();
    public String getName();
    public String getBarcode();

    public void changeName(Context ctx, String n);
    public void changeBarcode(Context ctx, String n);
}
