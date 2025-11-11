package com.example.myapplication_test.backend.recipemanager;

import android.content.Context;
import android.util.Log;

import com.example.myapplication_test.backend.usermanager.Role;
import com.example.myapplication_test.backend.usermanager.UserManager;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;

import java.net.UnknownHostException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class Ingredient implements IngredientInterface {
    private int id;
    private String name;
    private String barcode;

    //creating constructor
    public Ingredient(String name, String barcode) {
        this.name = name;
        this.barcode = barcode;
        this.id = ++IngredientManager.new_id;
    }

    //loading from db constructor
    public Ingredient(int id, String name, String barcode) {
        this.name = name;
        this.barcode = barcode;
        this.id = id;
    }


    @Override
    public String getName() {
        return this.name;
    }

    ;

    @Override
    public int getId() {
        return this.id;
    }

    @Override
    public String getBarcode() {
        return this.barcode;
    }

    public void changeName(Context context, String n) {
        this.name = n;
        IngredientManager.modifyIngredient(context, this, "name", n);
    }

    public void changeBarcode(Context context, String n) {
        this.barcode = n;
        IngredientManager.modifyIngredient(context, this, "barcode", n);
    }

    public double[] getNutritionalFacts() { // format: double array with params:[energy, fat, carbohydrates, sugars, proteins]

        double[] retrn = new double[6];
        String url = "https://world.openfoodfacts.net/api/v2/product/"+barcode+"?fields=nutriments.energy_100g,nutriments.fat_100g,nutriments.carbohydrates_100g,nutriments.sugars_100g,nutriments.protein_100g,quantity";
        URL raw_data;
        try {
            raw_data = new URL(url);
        } catch (MalformedURLException e) {
            System.out.println(e);
            return retrn;
        }
        //{"code":"3017620425035","product":{"nutriments":{"carbohydrates_100g":57.5,
        // "energy_100g":2252,"fat_100g":30.9,"sugars_100g":56.3}},"status":1,"status_verbose":"product found"}
        HttpURLConnection conn = null;
        try {
            conn = (HttpURLConnection) raw_data.openConnection();
        } catch (IOException e) {
            System.out.println(e);
            return retrn;
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(conn.getInputStream()))) {
            String line = reader.readLine();
            if (line.contains("\"product\":{}")) return retrn;
            Log.d("buyt",line);
            String[] info = line.split("\\{")[3].split("\\}")[0].split(",");
            String[] info_qtity = line.split("\\{")[3].split("\\}")[1].split("," )[1].split(" ");

            for (String dat : info)
            {
                String[] data = dat.split(":");
                switch (data[0])
                {
                    case "\"energy_100g\"" -> retrn[0] = Double.parseDouble(data[1]);
                    case "\"fat_100g\"" -> retrn[1] = Double.parseDouble(data[1]);
                    case "\"carbohydrates_100g\"" -> retrn[2] = Double.parseDouble(data[1]);
                    case "\"sugars_100g\"" -> retrn[3] = Double.parseDouble(data[1]);
                    case "\"proteins_100g\"" -> retrn[4] = Double.parseDouble(data[1]);
                }
            }
            switch(info_qtity[1].split("\"")[0])
            {
                case "kg" -> retrn[5] = 1000.0;
                case "hg" -> retrn[5] = 100.0;
                case "dag" -> retrn[5] = 10.0;
                case "g" -> retrn[5] = 1.0;
                case "dg" -> retrn[5] = 0.1;
                case "cg" -> retrn[5] = 0.01;
                case "mg" -> retrn[5] = 0.001;

                case "kl" -> retrn[5] = 1000.0;
                case "hl" -> retrn[5] = 100.0;
                case "dal" -> retrn[5] = 10.0;
                case "l" -> retrn[5] = 1.0;
                case "dl" -> retrn[5] = 0.1;
                case "cl" -> retrn[5] = 0.01;
                case "ml" -> retrn[5] = 0.001;
            }
            retrn[5] *= Integer.parseInt(info_qtity[0].toLowerCase().split("\"quantity\":\"")[1]);
            System.out.println(retrn[5]);

        } catch (IOException e) {
            System.out.println(e);
            return retrn;
        }
        conn.disconnect();
        return retrn;
    }

}
