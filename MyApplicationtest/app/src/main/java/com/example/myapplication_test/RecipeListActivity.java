package com.example.myapplication_test;

import android.content.Intent;
import android.os.Bundle;
import android.os.StrictMode;
import android.view.MenuItem;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication_test.backend.recipemanager.Recipe;
import com.example.myapplication_test.backend.recipemanager.RecipeManager;
import com.example.myapplication_test.backend.recipemanager.IngredientManager;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RecipeListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private RecipeAdapter adapter;
    private List<Recipe> recipes;
    private static final int REQUEST_CODE_ADD_RECIPE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_recipe_list);

        if (android.os.Build.VERSION.SDK_INT > 9) {
            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);
        }


        // Charger les données depuis SQLite au démarrage
        IngredientManager.loadIngredientsFromDB(this);
        RecipeManager.loadRecipesFromDB(this);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbarR);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        recyclerView = findViewById(R.id.rvRecipes);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        recipes = new ArrayList<>(RecipeManager.getAllRecipes());
        adapter = new RecipeAdapter(recipes, new RecipeAdapter.Listener() {
            @Override
            public void onEdit(Recipe recipe) {
                onEditRecipe(recipe);
            }

            @Override
            public void onDelete(Recipe recipe) {
                onDeleteRecipe(recipe);
            }

            @Override
            public void onIngredientsClick(Recipe recipe) {
                Intent intent = new Intent(RecipeListActivity.this, IngredientsActivity.class);
                intent.putExtra("recipeId", recipe.getId()); // Utiliser l'ID au lieu du nom
                startActivity(intent);
            }
            @Override
            public void onBilanClik(Recipe recipe) {
                Intent intent = new Intent(RecipeListActivity.this, NutritionSummaryActivity.class);
                double[] nutritionValues = RecipeManager.getBilanOfRecipe(recipe.getId());  // getNutritionValues est la methode présente dans recipe pour recupere le bilan

                // Exemple statique sinon :
                //List<Double> nutritionValues = Arrays.asList(250.0, 10.0, 30.0, 5.0, 15.0);

                intent.putExtra("nutrition_values", (Serializable) nutritionValues);
                startActivity(intent);
            }

        });

        recyclerView.setAdapter(adapter);

        Button btnAddRecipe = findViewById(R.id.btnAddRecipe);
        btnAddRecipe.setOnClickListener(view -> {
            Intent intent = new Intent(this, EditRecipeActivity.class);
            startActivityForResult(intent, REQUEST_CODE_ADD_RECIPE);
        });
        


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            int left = insets.getInsets(WindowInsetsCompat.Type.systemBars()).left;
            int top = insets.getInsets(WindowInsetsCompat.Type.systemBars()).top;
            int right = insets.getInsets(WindowInsetsCompat.Type.systemBars()).right;
            int bottom = insets.getInsets(WindowInsetsCompat.Type.systemBars()).bottom;
            v.setPadding(left, top, right, bottom);
            return insets;
        });
    }

    private void onEditRecipe(Recipe recipe) {
        Intent intent = new Intent(this, EditRecipeActivity.class);
        intent.putExtra("recipeId", recipe.getId()); // Utiliser l'ID au lieu du nom
        startActivityForResult(intent, REQUEST_CODE_ADD_RECIPE);
    }

    private void onDeleteRecipe(Recipe recipe) {
        RecipeManager.deleteRecipe(this, recipe); // Passer le contexte et l'objet Recipe
        recipes.remove(recipe);
        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_ADD_RECIPE && resultCode == RESULT_OK) {

            recipes.clear();
            recipes.addAll(new ArrayList<>(RecipeManager.getAllRecipes()));
            adapter.notifyDataSetChanged();
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
