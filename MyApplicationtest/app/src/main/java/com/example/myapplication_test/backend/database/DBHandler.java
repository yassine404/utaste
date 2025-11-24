package com.example.myapplication_test.backend.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import com.example.myapplication_test.backend.recipemanager.Ingredient;
import com.example.myapplication_test.backend.recipemanager.IngredientManager;
import com.example.myapplication_test.backend.recipemanager.Recipe;
import com.example.myapplication_test.backend.recipemanager.RecipeManager;
import com.example.myapplication_test.backend.salesmanager.Sale;
import com.example.myapplication_test.backend.salesmanager.SalesManager;
import com.example.myapplication_test.backend.usermanager.Role;
import com.example.myapplication_test.backend.usermanager.User;
import com.example.myapplication_test.backend.usermanager.UserManager;
import com.example.myapplication_test.backend.usermanager.users.Admin;
import com.example.myapplication_test.backend.usermanager.users.Chef;
import com.example.myapplication_test.backend.usermanager.users.Waiter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class DBHandler extends SQLiteOpenHelper
{

    SQLiteDatabase db;
    private static DBHandler instance;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NAME = "AppDB.db";

    //USERS
    public static final String USERS = "Users";

    public static final String USER_ID = "id";
    public static final String USER_NAME = "name";
    public static final String USER_PASS = "pass";
    public static final String USER_EMAIL = "email";

    public static final String USER_CREATIONDATE = "creationDate";
    public static final String USER_LASTMODIFICATIONDATE = "lastModificationDate";
    public static final String USER_ROLE = "role";

    //RECIPES
    public static final String RECIPES = "recipes";
    public static final String RECIPE_ID = "id";
    public static final String RECIPE_NAME = "name";
    public static final String RECIPE_IMAGE = "image";

    public static final String RECIPE_ITEM_N_QTITY = "ingredients_and_quantity";
    public static final String RECIPE_DESCRIPTION = "description";

    //INGREDIENTS
    public static final String INGREDIENTS = "ingredients";
    public static final String INGREDIENT_ID = "id";
    public static final String INGREDIENT_NAME = "name";
    public static final String INGREDIENT_BARCODE = "barcode";

    public static final String SALES = "sales";
    public static final String SALE_ID = "id";
    public static final String SALE_RECIPE_ID = "recipe_id";
    public static final String SALE_RATING = "rating";
    public static final String SALE_COMMENT = "comment";

    private static DBHandler mockInstance = null;

    public static void setMockInstance(DBHandler mock) {
        mockInstance = mock;
    }

    private DBHandler(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    public static synchronized DBHandler getInstance(Context context) {
        if (mockInstance != null) return mockInstance;
        if (instance == null) {
            instance = new DBHandler(context.getApplicationContext());
        }
        return instance;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CR_TABLE_USERS = "CREATE TABLE " +
                USERS +
                "("+
                USER_ID +
                " INTEGER PRIMARY KEY," +
                USER_NAME+
                " TEXT," +
                USER_PASS+
                " TEXT," +
                USER_EMAIL +
                " TEXT," +
                USER_CREATIONDATE +
                " TEXT," +
                USER_LASTMODIFICATIONDATE +
                " TEXT," +
                USER_ROLE +
                " TEXT CHECK (role IN ('ADMIN', 'CHEF', 'WAITER'))" +
                ")";
        db.execSQL(CR_TABLE_USERS);

        String CR_TABLE_RECIPES = "CREATE TABLE " +
                RECIPES +
                "("+
                RECIPE_ID +
                " INTEGER PRIMARY KEY," +
                RECIPE_NAME +
                " TEXT," +
                RECIPE_ITEM_N_QTITY +
                " TEXT," +
                RECIPE_IMAGE +
                " TEXT," +
                RECIPE_DESCRIPTION +
                " TEXT" +
                ")";
        db.execSQL(CR_TABLE_RECIPES);


        String CR_TABLE_INGREDIENTS = "CREATE TABLE " +
                INGREDIENTS +
                "("+
                INGREDIENT_ID +
                " INTEGER PRIMARY KEY," +
                INGREDIENT_NAME +
                " TEXT," +
                INGREDIENT_BARCODE +
                " TEXT" +
                ")";
        db.execSQL(CR_TABLE_INGREDIENTS);

        String CR_TABLE_SALES = "CREATE TABLE " +
                SALES +
                "("+
                SALE_ID +
                " INTEGER PRIMARY KEY," +
                SALE_RECIPE_ID +
                " INTEGER," +
                SALE_RATING +
                " DOUBLE," +
                SALE_COMMENT +
                " TEXT" +
                ")";
        db.execSQL(CR_TABLE_SALES);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + USERS);
        db.execSQL("DROP TABLE IF EXISTS " + RECIPES);
        db.execSQL("DROP TABLE IF EXISTS " + INGREDIENTS);
        db.execSQL("DROP TABLE IF EXISTS " + SALES);
        UserManager.users.clear();
        RecipeManager.recipes.clear();
        IngredientManager.ingredients.clear();
        SalesManager.sales.clear();
        onCreate(db);
    }





    public void insert(String table, Object... args)
    {
        db = this.getWritableDatabase();
        ContentValues cnt = new ContentValues();
        switch (table) {
            case USERS -> {
                cnt.put(USER_NAME, (String) args[0]);
                cnt.put(USER_PASS, (String) args[1]);
                cnt.put(USER_EMAIL, (String) args[2]);
                cnt.put(USER_CREATIONDATE, ((LocalDateTime) args[3]).format(formatter));
                cnt.put(USER_LASTMODIFICATIONDATE, ((LocalDateTime) args[4]).format(formatter));
                cnt.put(USER_ROLE, (String) args[5]);
            }
            case RECIPES -> {
                cnt.put(RECIPE_NAME, (String) args[0]);
                cnt.put(RECIPE_ITEM_N_QTITY, (String) args[1].toString());
                cnt.put(RECIPE_IMAGE, (String) args[2]);
                cnt.put(RECIPE_DESCRIPTION, (String) args[3]);
            }
            case INGREDIENTS -> {
                cnt.put(INGREDIENT_NAME, (String) args[0]);
                cnt.put(INGREDIENT_BARCODE, (String) args[1]);
            }
            case SALES -> {
                cnt.put(SALE_RECIPE_ID, (String) args[0]);
                cnt.put(SALE_RATING, (double) args[1]);
                cnt.put(SALE_COMMENT, (String) args[1]);
            }
        }
        db.insert(table, null, cnt);
    }

    public List<User> getAllUsers() {
        List<User> userList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(DBHandler.USERS, null, null, null, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(DBHandler.USER_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(DBHandler.USER_NAME));
                String pass = cursor.getString(cursor.getColumnIndexOrThrow(DBHandler.USER_PASS));
                String email = cursor.getString(cursor.getColumnIndexOrThrow(DBHandler.USER_EMAIL));
                String roleStr = cursor.getString(cursor.getColumnIndexOrThrow(DBHandler.USER_ROLE));
                String creationStr = cursor.getString(cursor.getColumnIndexOrThrow(DBHandler.USER_CREATIONDATE));
                String modifiedStr = cursor.getString(cursor.getColumnIndexOrThrow(DBHandler.USER_LASTMODIFICATIONDATE));

                Role role = Role.valueOf(roleStr);
                LocalDateTime creationDate = LocalDateTime.parse(creationStr);
                LocalDateTime modificationDate = LocalDateTime.parse(modifiedStr);

                User user = switch (role) {
                    case ADMIN -> new Admin(id, name, pass, email, creationDate, modificationDate);
                    case CHEF -> new Chef(id, name, pass, email, creationDate, modificationDate);
                    case WAITER -> new Waiter(id, name, pass, email, creationDate, modificationDate);
                };

                userList.add(user);
            } while (cursor.moveToNext());
        }

        cursor.close();
        //db.close();
        return userList;
    }


    public List<Recipe> getAllRecipes() {
        List<Recipe> recipeList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(DBHandler.RECIPES, null, null, null, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(DBHandler.RECIPE_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(DBHandler.RECIPE_NAME));
                String item_n_q = cursor.getString(cursor.getColumnIndexOrThrow(DBHandler.RECIPE_ITEM_N_QTITY));
                String image = cursor.getString(cursor.getColumnIndexOrThrow(DBHandler.RECIPE_IMAGE));
                String description = cursor.getString(cursor.getColumnIndexOrThrow(DBHandler.RECIPE_DESCRIPTION));

                //String to HashMap algorithm -> string format: {<key>=<value>, <key>=<value>, <key>=<value>}
                HashMap<Integer, Integer> item_n_q_hashmap = new HashMap<>();
                item_n_q = item_n_q.substring(1, item_n_q.length()-1); //remove parentheses
                String[] pairs = item_n_q.split(", "); // splits ingredients
                if (!item_n_q.isEmpty()) {
                    for (String pair : pairs) {
                        String[] couple = pair.split("=");
                        item_n_q_hashmap.put(Integer.parseInt(couple[0].trim()), Integer.parseInt(couple[1].trim()));
                    }
                }


                recipeList.add(new Recipe(id, name, item_n_q_hashmap, image, description));
            } while (cursor.moveToNext());
        }

        cursor.close();
        //db.close();
        return recipeList;
    }

    public List<Ingredient> getAllIngredients() {
        List<Ingredient> ingredientList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(DBHandler.INGREDIENTS, null, null, null, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(DBHandler.INGREDIENT_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(DBHandler.INGREDIENT_NAME));
                String barcode = cursor.getString(cursor.getColumnIndexOrThrow(DBHandler.INGREDIENT_BARCODE));

                Ingredient ingredient = new Ingredient(id, name, barcode);

                ingredientList.add(ingredient);
            } while (cursor.moveToNext());
        }

        cursor.close();
        //db.close();
        return ingredientList;
    }

    public List<Sale> getAllSales() {
        List<Sale> saleList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(DBHandler.SALES, null, null, null, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(DBHandler.SALE_ID));
                int recipe_id = cursor.getInt(cursor.getColumnIndexOrThrow(DBHandler.SALE_RECIPE_ID));
                double rating = cursor.getDouble(cursor.getColumnIndexOrThrow(DBHandler.SALE_RATING));
                String comment = cursor.getString(cursor.getColumnIndexOrThrow(DBHandler.SALE_COMMENT));

                Sale sale = new Sale(id, recipe_id, rating, comment);

                saleList.add(sale);
            } while (cursor.moveToNext());
        }

        cursor.close();
        //db.close();
        return saleList;
    }


//    public void deleteENTIREDatabase(Context context) //warning, irreversible
//    {
//        SQLiteDatabase db = this.getWritableDatabase();
//
//        for (User user : UserManager.getAllUsers())
//        {
//            //if (user.getRole() != Role.ADMIN && user.getRole() != Role.CHEF)
//            //{
//                UserManager.deleteUser(context, user);
//            //}
//        }
//
//        db.delete(RECIPES, null, null);
//        db.delete(INGREDIENTS, null, null);
//        Log.d("DBHandler", "Deleted database. Running new database version: "+DATABASE_VERSION);
//    }
public void deleteENTIREDatabase(Context context) // warning, irreversible
{
    SQLiteDatabase db = this.getWritableDatabase();

    List<User> temp_user = new ArrayList<>(UserManager.getAllUsers());
    // Supprimer uniquement les utilisateurs avec le rôle WAITER
    for (User user : temp_user)
    {
        Log.d("gf",user.getName()+" "+user.getId());
        if (user.getRole() == Role.WAITER) {
            UserManager.deleteUser(context, user);
            Log.d("gf","passed");
        }
    }
    Log.d("gf","visited");
    // Supprimer toutes les recettes et ingrédients
    db.execSQL("DELETE FROM "+ RECIPES);
    RecipeManager.recipes.clear();
    db.execSQL("DELETE FROM "+ INGREDIENTS);
    IngredientManager.ingredients.clear();
    db.execSQL("DELETE FROM "+ SALES);
    SalesManager.sales.clear();


    Log.d("DBHandler", "Deleted database: Waiters removed, all recipes & ingredients deleted. Running new DB version: "+DATABASE_VERSION);
}


}