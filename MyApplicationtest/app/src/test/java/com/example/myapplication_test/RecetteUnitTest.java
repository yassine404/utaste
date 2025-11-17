package com.example.myapplication_test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.myapplication_test.backend.database.DBHandler;
import com.example.myapplication_test.backend.recipemanager.Ingredient;
import com.example.myapplication_test.backend.recipemanager.IngredientManager;
import com.example.myapplication_test.backend.recipemanager.Recipe;
import com.example.myapplication_test.backend.recipemanager.RecipeManager;

import org.junit.Before;
import org.junit.Test;
import org.mockito.MockedStatic;

import java.util.HashMap;
import java.util.List;
import org.robolectric.RobolectricTestRunner;
import org.junit.runner.RunWith;

@RunWith(RobolectricTestRunner.class)
public class RecetteUnitTest {
    private Context mockContext;
    private DBHandler mockDb;

    @Before
    public void setUp() {
        mockContext = mock(Context.class);
        mockDb = mock(DBHandler.class);

        DBHandler.setMockInstance(mockDb);

        SQLiteDatabase mockDbInstance = mock(SQLiteDatabase.class);
        when(mockDb.getWritableDatabase()).thenReturn(mockDbInstance);

        IngredientManager.ingredients.clear();
        RecipeManager.recipes.clear();
    }

    @Test
    public void testManageIngredients() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            // test addIngredient
            IngredientManager.addIngredient(mockContext, "Tomato", "1234567890");
            List<Ingredient> ingredients = IngredientManager.getAllIngredients();
            assertEquals(1, ingredients.size());
            assertEquals("Tomato", ingredients.get(0).getName());
            assertEquals("1234567890", ingredients.get(0).getBarcode());
            assertEquals(1, ingredients.get(0).getId());
            assertEquals(ingredients.get(0), IngredientManager.getIngredientByBarcode("1234567890"));
            assertEquals(ingredients.get(0), IngredientManager.getIngredientById(1));
            verify(mockDb, times(1)).insert(eq(DBHandler.INGREDIENTS), eq("Tomato"), eq("1234567890"));

            // test modifyIngredient
            Ingredient testIngredient = ingredients.get(0);
            testIngredient.changeName(mockContext, "Cherry Tomato");
            testIngredient.changeBarcode(mockContext, "0987654321");
            ingredients = IngredientManager.getAllIngredients();
            assertEquals(1, ingredients.size());
            assertEquals("Cherry Tomato", ingredients.get(0).getName());
            assertEquals("0987654321", ingredients.get(0).getBarcode());
            assertEquals(1, ingredients.get(0).getId());
            assertEquals(ingredients.get(0), IngredientManager.getIngredientByBarcode("0987654321"));
            verify(mockDb.getWritableDatabase(), times(2)).update(eq(DBHandler.INGREDIENTS), any(), eq("id = ?"), any());

            // test deleteIngredient
            testIngredient = ingredients.get(0);
            IngredientManager.deleteIngredient(mockContext, testIngredient);
            ingredients = IngredientManager.getAllIngredients();
            assertEquals(0, ingredients.size());
            verify(mockDb.getWritableDatabase(), times(1)).delete(eq(DBHandler.INGREDIENTS), eq("id = ?"), any());
        }
    }

    @Test
    public void testManageMultipleIngredients() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            // Add multiple ingredients
            IngredientManager.addIngredient(mockContext, "Onion", "1111222233");
            IngredientManager.addIngredient(mockContext, "Garlic", "2222333344");
            IngredientManager.addIngredient(mockContext, "Pepper", "3333444455");

            List<Ingredient> ingredients = IngredientManager.getAllIngredients();
            assertEquals(3, ingredients.size());

            // Verify each ingredient
            assertEquals("Onion", ingredients.get(0).getName());
            assertEquals("Garlic", ingredients.get(1).getName());
            assertEquals("Pepper", ingredients.get(2).getName());

            // Test retrieval by barcode
            assertNotNull(IngredientManager.getIngredientByBarcode("1111222233"));
            assertNotNull(IngredientManager.getIngredientByBarcode("2222333344"));
            assertNotNull(IngredientManager.getIngredientByBarcode("3333444455"));

            verify(mockDb, times(3)).insert(eq(DBHandler.INGREDIENTS), any(), any());
        }
    }

    @Test
    public void testManageRecipes() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            // First add some ingredients
            IngredientManager.addIngredient(mockContext, "Flour", "1111111111");
            IngredientManager.addIngredient(mockContext, "Sugar", "2222222222");

            // test addRecipe
            HashMap<Integer, Integer> ingredients = new HashMap<>();
            ingredients.put(1, 50);
            ingredients.put(2, 30);

            RecipeManager.addRecipe(mockContext, "Cake", ingredients, "image_path.jpg", "A delicious cake");
            List<Recipe> recipes = RecipeManager.getAllRecipes();
            assertEquals(1, recipes.size());
            assertEquals("Cake", recipes.get(0).getName());
            assertEquals("A delicious cake", recipes.get(0).getDescription());
            assertEquals("image_path.jpg", recipes.get(0).getImage());
            assertEquals(1, recipes.get(0).getId());
            assertEquals(recipes.get(0), RecipeManager.getRecipeById(1));
            assertEquals(2, recipes.get(0).getIngredientsReference().size());
            verify(mockDb, times(1)).insert(eq(DBHandler.RECIPES), eq("Cake"), eq(ingredients), eq("image_path.jpg"), eq("A delicious cake"));

            // test modifyRecipe
            Recipe testRecipe = recipes.get(0);
            testRecipe.changeName(mockContext, "Chocolate Cake");
            testRecipe.changeDescription(mockContext, "A rich chocolate cake");
            testRecipe.changeImage(mockContext, "new_image.jpg");
            recipes = RecipeManager.getAllRecipes();
            assertEquals(1, recipes.size());
            assertEquals("Chocolate Cake", recipes.get(0).getName());
            assertEquals("A rich chocolate cake", recipes.get(0).getDescription());
            assertEquals("new_image.jpg", recipes.get(0).getImage());
            assertEquals(1, recipes.get(0).getId());
            verify(mockDb.getWritableDatabase(), times(3)).update(eq(DBHandler.RECIPES), any(), eq("id = ?"), any());

            // test addIngredient to recipe
            testRecipe.addIngredient(mockContext, 1, 60); // Change flour to 60%
            assertEquals(60, (int) testRecipe.getIngredientsReference().get(1));
            verify(mockDb.getWritableDatabase(), times(4)).update(eq(DBHandler.RECIPES), any(), eq("id = ?"), any());

            // test modifyIngredientQuantity
            testRecipe.modifyIngredientQuantity(mockContext, 2, 40); // Change sugar to 40%
            assertEquals(40, (int) testRecipe.getIngredientsReference().get(2));
            verify(mockDb.getWritableDatabase(), times(5)).update(eq(DBHandler.RECIPES), any(), eq("id = ?"), any());

            // test removeIngredient
            testRecipe.removeIngredient(mockContext, 2); // Remove sugar
            assertFalse(testRecipe.getIngredientsReference().containsKey(2));
            assertEquals(1, testRecipe.getIngredientsReference().size());
            verify(mockDb.getWritableDatabase(), times(6)).update(eq(DBHandler.RECIPES), any(), eq("id = ?"), any());

            // test deleteRecipe
            testRecipe = recipes.get(0);
            RecipeManager.deleteRecipe(mockContext, testRecipe);
            recipes = RecipeManager.getAllRecipes();
            assertEquals(0, recipes.size());
            verify(mockDb.getWritableDatabase(), times(1)).delete(eq(DBHandler.RECIPES), eq("id = ?"), any());
        }
    }

    @Test
    public void testManageMultipleRecipes() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            // Add ingredients
            IngredientManager.addIngredient(mockContext, "Cheese", "5555666677");
            IngredientManager.addIngredient(mockContext, "Milk", "6666777788");
            IngredientManager.addIngredient(mockContext, "Eggs", "7777888899");

            // Add multiple recipes
            HashMap<Integer, Integer> recipe1Ingredients = new HashMap<>();
            recipe1Ingredients.put(1, 70);
            recipe1Ingredients.put(2, 30);
            RecipeManager.addRecipe(mockContext, "Cheese Sauce", recipe1Ingredients, "cheese.jpg", "Creamy cheese sauce");

            HashMap<Integer, Integer> recipe2Ingredients = new HashMap<>();
            recipe2Ingredients.put(2, 50);
            recipe2Ingredients.put(3, 50);
            RecipeManager.addRecipe(mockContext, "Scrambled Eggs", recipe2Ingredients, "eggs.jpg", "Fluffy scrambled eggs");

            List<Recipe> recipes = RecipeManager.getAllRecipes();
            assertEquals(2, recipes.size());
            assertEquals("Cheese Sauce", recipes.get(0).getName());
            assertEquals("Scrambled Eggs", recipes.get(1).getName());

            verify(mockDb, times(2)).insert(eq(DBHandler.RECIPES), any(), any(), any(), any());
        }
    }

    @Test
    public void testGetBilanOfRecipe() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            IngredientManager.addIngredient(mockContext, "Flour", "1111111111");
            IngredientManager.addIngredient(mockContext, "Sugar", "2222222222");

            Ingredient flour = IngredientManager.getIngredientById(1);
            Ingredient sugar = IngredientManager.getIngredientById(2);

            Ingredient mockFlour = spy(flour);
            Ingredient mockSugar = spy(sugar);

            double[] flourNutrition = {1500.0, 2.0, 75.0, 1.0, 10.0, 1000.0};
            double[] sugarNutrition = {1700.0, 0.0, 99.0, 99.0, 0.0, 1000.0};

            when(mockFlour.getNutritionalFacts()).thenReturn(flourNutrition);
            when(mockSugar.getNutritionalFacts()).thenReturn(sugarNutrition);

            IngredientManager.ingredients.set(0, mockFlour);
            IngredientManager.ingredients.set(1, mockSugar);

            HashMap<Integer, Integer> ingredients = new HashMap<>();
            ingredients.put(1, 60);
            ingredients.put(2, 40);
            RecipeManager.addRecipe(mockContext, "Sweet Bread", ingredients, "bread.jpg", "Sweet bread recipe");

            double[] bilan = RecipeManager.getBilanOfRecipe(1);

            assertNotNull(bilan);
            assertEquals(5, bilan.length);
            assertTrue("Energy should be greater than 0", bilan[0] > 0);
            assertTrue("Fat should be greater than 0", bilan[1] >= 0);
            assertTrue("Carbohydrates should be greater than 0", bilan[2] > 0);
            assertTrue("Sugars should be greater than 0", bilan[3] > 0);
            assertTrue("Proteins should be greater than 0", bilan[4] > 0);

            verify(mockFlour, atLeastOnce()).getNutritionalFacts();
            verify(mockSugar, atLeastOnce()).getNutritionalFacts();
        }
    }

    @Test
    public void testGetBilanOfRecipeWithDifferentProportions() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            IngredientManager.addIngredient(mockContext, "Butter", "8888999900");
            IngredientManager.addIngredient(mockContext, "Cocoa", "9999000011");

            Ingredient butter = IngredientManager.getIngredientById(1);
            Ingredient cocoa = IngredientManager.getIngredientById(2);

            Ingredient mockButter = spy(butter);
            Ingredient mockCocoa = spy(cocoa);

            double[] butterNutrition = {3000.0, 80.0, 5.0, 2.0, 1.0, 500.0};
            double[] cocoaNutrition = {1200.0, 15.0, 60.0, 5.0, 20.0, 100.0};

            when(mockButter.getNutritionalFacts()).thenReturn(butterNutrition);
            when(mockCocoa.getNutritionalFacts()).thenReturn(cocoaNutrition);

            IngredientManager.ingredients.set(0, mockButter);
            IngredientManager.ingredients.set(1, mockCocoa);

            HashMap<Integer, Integer> ingredients = new HashMap<>();
            ingredients.put(1, 80);
            ingredients.put(2, 20);
            RecipeManager.addRecipe(mockContext, "Chocolate Butter", ingredients, "choco.jpg", "Rich chocolate butter");

            double[] bilan = RecipeManager.getBilanOfRecipe(1);

            assertNotNull(bilan);
            assertEquals(5, bilan.length);
            assertTrue("Energy should be greater than 0", bilan[0] > 0);
            assertTrue("Fat should be high due to butter", bilan[1] > 10);
            assertTrue("Carbohydrates should be greater than 0", bilan[2] > 0);

            verify(mockButter, atLeastOnce()).getNutritionalFacts();
            verify(mockCocoa, atLeastOnce()).getNutritionalFacts();
        }
    }

    @Test
    public void testGetBilanOfRecipeWithNonExistentRecipe() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            double[] bilan = RecipeManager.getBilanOfRecipe(999);

            assertNotNull(bilan);
            assertEquals(5, bilan.length);
            assertEquals(0.0, bilan[0], 0.001);
            assertEquals(0.0, bilan[1], 0.001);
            assertEquals(0.0, bilan[2], 0.001);
            assertEquals(0.0, bilan[3], 0.001);
            assertEquals(0.0, bilan[4], 0.001);
        }
    }

    @Test
    public void testGetBilanOfRecipeWithEmptyIngredients() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            HashMap<Integer, Integer> emptyIngredients = new HashMap<>();
            RecipeManager.addRecipe(mockContext, "Empty Recipe", emptyIngredients, "empty.jpg", "Recipe with no ingredients");

            double[] bilan = RecipeManager.getBilanOfRecipe(1);

            assertNotNull(bilan);
            assertEquals(5, bilan.length);
            assertEquals(0.0, bilan[0], 0.001);
            assertEquals(0.0, bilan[1], 0.001);
            assertEquals(0.0, bilan[2], 0.001);
            assertEquals(0.0, bilan[3], 0.001);
            assertEquals(0.0, bilan[4], 0.001);
        }
    }

    @Test
    public void testIsIngredientUsed() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            IngredientManager.addIngredient(mockContext, "Salt", "1010101010");
            IngredientManager.addIngredient(mockContext, "Vanilla", "2020202020");

            HashMap<Integer, Integer> ingredients = new HashMap<>();
            ingredients.put(1, 100);
            RecipeManager.addRecipe(mockContext, "Salty Dish", ingredients, "salt.jpg", "Very salty");

            assertTrue(RecipeManager.isIngredientUsed(1));
            assertFalse(RecipeManager.isIngredientUsed(2));
        }
    }

    @Test
    public void testIsIngredientUsedInMultipleRecipes() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            IngredientManager.addIngredient(mockContext, "Oil", "3030303030");
            IngredientManager.addIngredient(mockContext, "Vinegar", "4040404040");
            IngredientManager.addIngredient(mockContext, "Mustard", "5050505050");

            HashMap<Integer, Integer> recipe1 = new HashMap<>();
            recipe1.put(1, 70);
            recipe1.put(2, 30);
            RecipeManager.addRecipe(mockContext, "Vinaigrette", recipe1, "vinaigrette.jpg", "Classic dressing");

            HashMap<Integer, Integer> recipe2 = new HashMap<>();
            recipe2.put(1, 50);
            recipe2.put(3, 50);
            RecipeManager.addRecipe(mockContext, "Mustard Sauce", recipe2, "mustard.jpg", "Tangy sauce");

            assertTrue(RecipeManager.isIngredientUsed(1)); // Oil used in both
            assertTrue(RecipeManager.isIngredientUsed(2)); // Vinegar used in recipe1
            assertTrue(RecipeManager.isIngredientUsed(3)); // Mustard used in recipe2
        }
    }
}