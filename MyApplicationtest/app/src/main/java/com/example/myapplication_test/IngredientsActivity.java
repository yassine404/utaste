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

import com.example.myapplication_test.backend.testfron.Ingredient;
import com.example.myapplication_test.backend.testfron.RecipeRepository;

import java.util.List;

public class IngredientsActivity extends AppCompatActivity implements IngredientsAdapter.Listener {

    private RecyclerView recyclerView;
    private IngredientsAdapter adapter;
    private List<Ingredient> ingredients;
    private TextView tvEmpty;
    private String recipeName;  // stocke le nom de la recette utilisée

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ingredients);

        // Récupère le nom de la recette depuis l’intent
        recipeName = getIntent().getStringExtra("recipeName");
        Log.d("DebugRecipe", "Nom recette reçu dans IngredientsActivity : " + recipeName);

        // Charge les ingrédients à partir du RecipeRepository (singleton)
        // TODO: Récupérer les ingrédients depuis SQLite via DAO
        ingredients = RecipeRepository.getInstance().getIngredients(recipeName);
        Log.d("DebugRecipe", "Nombre d’ingrédients chargés : " + ingredients.size());

        // Configure le RecyclerView
        recyclerView = findViewById(R.id.rvIngredients);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        tvEmpty = findViewById(R.id.tvEmptyIngredients);

        adapter = new IngredientsAdapter(ingredients, this);
        recyclerView.setAdapter(adapter);

        updateListVisibility();

        // Bouton d’ajout d’un ingrédient
        Button btnAddIngredient = findViewById(R.id.btnAddIngredient);
        btnAddIngredient.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddEditIngredientActivity.class);
            intent.putExtra("recipeName", recipeName);
            startActivityForResult(intent, 101);
        });

        // Gestion dynamique des marges
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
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
        intent.putExtra("recipeName", recipeName);
        intent.putExtra("ingredient", ingredient);
        startActivityForResult(intent, 101);
    }

    @Override
    public void onDelete(Ingredient ingredient) {
        RecipeRepository.getInstance().removeIngredient(recipeName, ingredient);
        // TODO: Supprimer un ingrédient de la base SQLite via DAO
        ingredients.remove(ingredient);
        adapter.notifyDataSetChanged();
        updateListVisibility();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 101 && resultCode == RESULT_OK) {
            // Recharge les ingrédients depuis le repository
            ingredients = RecipeRepository.getInstance().getIngredients(recipeName);
            adapter.setIngredients(ingredients); // ajoute cette méthode dans ton adaptateur
            adapter.notifyDataSetChanged();

            Log.d("IngredientsActivity", "Liste après refresh (" + recipeName + ") -> " + ingredients.size());
            adapter.notifyDataSetChanged();
            updateListVisibility();
        }
    }

    @Override
    public void onItemClick(Ingredient ingredient) {
        // (facultatif) gestion d’un clic sur un ingrédient
    }
}
