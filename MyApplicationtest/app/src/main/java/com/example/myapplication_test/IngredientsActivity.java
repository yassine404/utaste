package com.example.myapplication_test;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication_test.backend.recipemanager.Ingredient;
import com.example.myapplication_test.backend.recipemanager.IngredientManager;
import com.example.myapplication_test.backend.recipemanager.Recipe;
import com.example.myapplication_test.backend.recipemanager.RecipeManager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IngredientsActivity extends AppCompatActivity implements IngredientsAdapter.Listener {

    private RecyclerView recyclerView;
    private IngredientsAdapter adapter;
    private List<Ingredient> ingredients; // Liste simple d'ingrédients
    private HashMap<Integer, Integer> quantitiesMap; // Map des quantités
    private TextView tvEmpty;
    private int recipeId;
    private Recipe recipe;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ingredients);

        // Récupère l'ID de la recette
        recipeId = getIntent().getIntExtra("recipeId", -1);

        if (recipeId == -1) {
            Log.e("IngredientsActivity", "ID de recette invalide");
            finish();
            return;
        }

        // Charger la recette
        recipe = RecipeManager.getRecipeById(recipeId);

        if (recipe == null) {
            Log.e("IngredientsActivity", "Recette non trouvée");
            finish();
            return;
        }

        // Charger les ingrédients
        loadIngredients();

        // Configure le RecyclerView
        recyclerView = findViewById(R.id.rvIngredients);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        tvEmpty = findViewById(R.id.tvEmptyIngredients);

        adapter = new IngredientsAdapter(ingredients, quantitiesMap, true,this);
        recyclerView.setAdapter(adapter);

        updateListVisibility();

        // Bouton d'ajout
        Button btnAddIngredient = findViewById(R.id.btnAddIngredient);
        btnAddIngredient.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddEditIngredientActivity.class);
            intent.putExtra("recipeId", recipeId);
            startActivityForResult(intent, 101);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void loadIngredients() {
        ingredients = new ArrayList<>();
        quantitiesMap = new HashMap<>();

        // Copier la map des quantités
        quantitiesMap.putAll(recipe.getIngredientsReference());

        // Charger les objets Ingredient
        for (Integer ingredientId : quantitiesMap.keySet()) {
            Ingredient ingredient = IngredientManager.getIngredientById(ingredientId);
            if (ingredient != null) {
                ingredients.add(ingredient);
            }
        }

        Log.d("IngredientsActivity", "Ingrédients chargés : " + ingredients.size());
    }

    private void updateListVisibility() {
        if (ingredients.isEmpty()) {
            tvEmpty.setVisibility(TextView.VISIBLE);
            recyclerView.setVisibility(RecyclerView.GONE);
        } else {
            tvEmpty.setVisibility(TextView.GONE);
            recyclerView.setVisibility(RecyclerView.VISIBLE);
        }
    }

    @Override
    public void onEdit(Ingredient ingredient) {
        Intent intent = new Intent(this, AddEditIngredientActivity.class);
        intent.putExtra("recipeId", recipeId);
        intent.putExtra("ingredientId", ingredient.getId());
        intent.putExtra("currentQuantity", quantitiesMap.get(ingredient.getId()));
        startActivityForResult(intent, 101);
    }

    @Override
    public void onDelete(Ingredient ingredient) {
        // Supprimer de la recette
        recipe.removeIngredient(this, ingredient.getId());

        // Supprimer localement
        ingredients.remove(ingredient);
        quantitiesMap.remove(ingredient.getId());

        adapter.notifyDataSetChanged();
        updateListVisibility();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 101 && resultCode == RESULT_OK) {
            // Recharger
            recipe = RecipeManager.getRecipeById(recipeId);
            loadIngredients();

            adapter.setIngredients(ingredients, quantitiesMap);
            adapter.notifyDataSetChanged();
            updateListVisibility();
        }
    }

    @Override
    public void onItemClick(Ingredient ingredient) {
        // facultatif
    }
}
