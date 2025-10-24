package com.example.myapplication_test;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication_test.backend.testfron.RecipeRepository;
import com.journeyapps.barcodescanner.ScanOptions;
import com.journeyapps.barcodescanner.ScanContract;


import com.example.myapplication_test.backend.testfron.Ingredient;
import com.example.myapplication_test.backend.testfron.IngredientManager;
import com.example.myapplication_test.backend.testfron.Recipe;

import java.util.List;

public class AddEditIngredientActivity extends AppCompatActivity {
    private EditText etTitle, etQuantity;
    private Recipe recipe;
    private Ingredient ingredient;

    private final ActivityResultLauncher<ScanOptions> barcodeLauncher = registerForActivityResult(
            new ScanContract(),
            result -> {
                if (result.getContents() != null) {
                    etTitle.setText(result.getContents());
                }
            });
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_edit_ingredient);

        String recipeName = getIntent().getStringExtra("recipeName");
        Log.d("DebugRecipe", "Nom recette reçu dans AddEditIngredientActivity : " + recipeName);

        ingredient = (Ingredient) getIntent().getSerializableExtra("ingredient");
        Log.d("DebugRecipe", "Recipe dans AddEditIngredientActivity : " + System.identityHashCode(recipe));


        etTitle = findViewById(R.id.etIngredientTitle);
        etQuantity = findViewById(R.id.etIngredientQuantity);
        Button btnScanQr = findViewById(R.id.btnScanQr);

        btnScanQr.setOnClickListener(v -> {
            ScanOptions options = new ScanOptions();
            options.setPrompt("Scannez le QR code");
            options.setBeepEnabled(true);
            options.setOrientationLocked(true);
            barcodeLauncher.launch(options);
        });

        if (ingredient != null) {
            etTitle.setText(ingredient.getTitle());
            etQuantity.setText(String.valueOf(ingredient.getQuantityPercent()));
        }

        Button btnSave = findViewById(R.id.btnSaveIngredient);
        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            double quantity;

            try {
                quantity = Double.parseDouble(etQuantity.getText().toString().trim());
            } catch (NumberFormatException e) {
                etQuantity.setError("Quantité invalide");
                return;
            }

            if (ingredient == null) {
                // Création de nouvel ingrédient
                ingredient = new Ingredient("QR_CODE_PLACEHOLDER", title, quantity);
                // TODO: Remplacer l'ajout d'ingrédient en mémoire par insertion SQLite via DAO
                RecipeRepository.getInstance().addIngredient(recipeName, ingredient);
            } else {
                // Mise à jour de l'ingrédient existant
                ingredient.setTitle(title);
                ingredient.setQuantityPercent(quantity);

                // Mets à jour la liste dans RecipeRepository

                // TODO: Remplacer la mise à jour de liste en mémoire par update SQLite via DAO
                List<Ingredient> ingredients = RecipeRepository.getInstance().getIngredients(recipeName);
                int index = ingredients.indexOf(ingredient);
                if (index != -1) {
                    ingredients.set(index, ingredient);
                }
            }

            setResult(RESULT_OK);
            finish();
        });



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}