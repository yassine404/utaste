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
            ingredients.put(1, 60); // 60% flour
            ingredients.put(2, 40); // 40% sugar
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
}
