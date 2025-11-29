package com.example.myapplication_test;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.journeyapps.barcodescanner.ScanOptions;
import com.journeyapps.barcodescanner.ScanContract;

import com.example.myapplication_test.backend.recipemanager.Ingredient;
import com.example.myapplication_test.backend.recipemanager.IngredientManager;
import com.example.myapplication_test.backend.recipemanager.Recipe;
import com.example.myapplication_test.backend.recipemanager.RecipeManager;

import java.util.List;

public class AddEditIngredientActivity extends AppCompatActivity {
    private AutoCompleteTextView actvIngredientTitle;
    private EditText etQuantity;
    private int recipeId; // ID de la recette
    private Integer ingredientId; // null = mode ajout, non-null = mode édition
    private String scannedBarcode; // Code-barres scanné

    private List<Ingredient> ingredientsList;

    private final ActivityResultLauncher<ScanOptions> barcodeLauncher = registerForActivityResult(
            new ScanContract(),
            result -> {
                if (result.getContents() != null) {
                    scannedBarcode = result.getContents();
                    handleScannedBarcode(scannedBarcode);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_edit_ingredient);

        // Récupérer l'ID de la recette
        recipeId = getIntent().getIntExtra("recipeId", -1);
        if (recipeId == -1) {
            Log.e("AddEditIngredient", "ID de recette invalide");
            finish();
            return;
        }

        // Récupérer l'ID de l'ingrédient (pour le mode édition)
        ingredientId = getIntent().getIntExtra("ingredientId", -1);
        if (ingredientId == -1) ingredientId = null; // Mode ajout

        int currentQuantity = getIntent().getIntExtra("currentQuantity", 0);

        Log.d("AddEditIngredient", "RecipeId: " + recipeId + ", IngredientId: " + ingredientId);

        actvIngredientTitle = findViewById(R.id.actvIngredientTitle);
        etQuantity = findViewById(R.id.etIngredientQuantity);
        Button btnScanQr = findViewById(R.id.btnScanQr);

        // Barre de recherche : suggestions noms ingrédients
        ingredientsList = IngredientManager.getAllIngredients();
        String[] ingredientNames = ingredientsList.stream().map(Ingredient::getName).toArray(String[]::new);
        android.widget.ArrayAdapter<String> adapter = new android.widget.ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, ingredientNames);
        actvIngredientTitle.setAdapter(adapter);

        btnScanQr.setOnClickListener(v -> {
            ScanOptions options = new ScanOptions();
            options.setPrompt("Scannez le code-barres de l'ingrédient");
            options.setBeepEnabled(true);
            options.setOrientationLocked(true);
            options.setDesiredBarcodeFormats(ScanOptions.ALL_CODE_TYPES);
            barcodeLauncher.launch(options);
        });

        // Mode édition : pré-remplir les champs
        if (ingredientId != null) {
            Ingredient ingredient = IngredientManager.getIngredientById(ingredientId);
            if (ingredient != null) {
                actvIngredientTitle.setText(ingredient.getName());
                actvIngredientTitle.setEnabled(false); // Empêcher modification du nom en édition
                btnScanQr.setEnabled(false); // Désactiver scan en édition
            }
            etQuantity.setText(String.valueOf(currentQuantity));
        }

        Button btnSave = findViewById(R.id.btnSaveIngredient);
        btnSave.setOnClickListener(v -> {
            String name = actvIngredientTitle.getText().toString().trim();
            int quantity;

            if (name.isEmpty()) {
                actvIngredientTitle.setError("Veuillez scanner ou sélectionner un ingrédient");
                return;
            }

            try {
                quantity = Integer.parseInt(etQuantity.getText().toString().trim());
            } catch (NumberFormatException e) {
                etQuantity.setError("Quantité invalide");
                return;
            }

            // Récupérer la recette depuis le backend
            Recipe recipe = RecipeManager.getRecipeById(recipeId);

            if (recipe == null) {
                Toast.makeText(this, "Erreur : recette introuvable", Toast.LENGTH_SHORT).show();
                return;
            }

            if (ingredientId == null) {
                // MODE AJOUT : ajouter l'ingrédient à la recette
                Ingredient ingredient;
                // Si on a scanné, tente de retrouver, sinon par sélection manuelle
                if (scannedBarcode != null) {
                    ingredient = IngredientManager.getIngredientByBarcode(scannedBarcode);
                } else {
                    ingredient = ingredientsList.stream()
                            .filter(i -> i.getName().equals(name))
                            .findFirst()
                            .orElse(null);
                }

                if (ingredient != null) {
                    recipe.addIngredient(this, ingredient.getId(), quantity);
                    Toast.makeText(this, "Ingrédient ajouté à la recette", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Erreur : ingrédient introuvable", Toast.LENGTH_SHORT).show();
                    return;
                }
            } else {
                // MODE ÉDITION : modifier seulement la quantité
                recipe.modifyIngredientQuantity(this, ingredientId, quantity);
                Toast.makeText(this, "Quantité mise à jour", Toast.LENGTH_SHORT).show();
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

    /**
     * Gère le code-barres scanné
     */
    private void handleScannedBarcode(String barcode) {
        // Chercher si l'ingrédient existe déjà dans la base globale
        Ingredient existingIngredient = IngredientManager.getIngredientByBarcode(barcode);

        if (existingIngredient != null) {
            actvIngredientTitle.setText(existingIngredient.getName());
            Toast.makeText(this, "Ingrédient trouvé : " + existingIngredient.getName(), Toast.LENGTH_SHORT).show();
        } else {
            showCreateIngredientDialog(barcode);
        }
    }

    /**
     * Dialogue pour créer un nouvel ingrédient si le code-barres n'existe pas
     */
    private void showCreateIngredientDialog(String barcode) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Nouvel ingrédient");
        builder.setMessage("Cet ingrédient n'existe pas. Entrez son nom :");

        final EditText input = new EditText(this);
        input.setHint("Nom de l'ingrédient");
        builder.setView(input);

        builder.setPositiveButton("Créer", (dialog, which) -> {
            String ingredientName = input.getText().toString().trim();
            if (!ingredientName.isEmpty()) {
                IngredientManager.addIngredient(this, ingredientName, barcode);
                actvIngredientTitle.setText(ingredientName);
                Toast.makeText(this, "Ingrédient créé : " + ingredientName, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Nom invalide", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Annuler", (dialog, which) -> dialog.cancel());
        builder.show();
    }
}
