package com.example.myapplication_test.backend.recipemanager;

import android.content.Context;

import com.example.myapplication_test.backend.usermanager.Role;
import com.example.myapplication_test.backend.usermanager.UserManager;

import java.time.LocalDateTime;

public class Ingredient implements IngredientInterface {
    private int id;
    private String name;
    private String barcode;

    //creating constructor
    public Ingredient(String name, String barcode)
    {
        this.name = name;
        this.barcode = barcode;
        this.id = ++IngredientManager.new_id;
    }
    //loading from db constructor
    public Ingredient(int id, String name, String barcode)
    {
        this.name = name;
        this.barcode = barcode;
        this.id = id;
    }


    @Override
    public String getName() {return this.name;};
    @Override
    public int getId() {return this.id;}
    @Override
    public String getBarcode() {return this.barcode;}

    public void changeName(Context context, String n)
    {
        this.name = n;
        IngredientManager.modifyIngredient(context, this, "name", n);
    }
    public void changeBarcode(Context context, String n)
    {
        this.barcode = n;
        IngredientManager.modifyIngredient(context, this, "barcode", n);
    }

}
