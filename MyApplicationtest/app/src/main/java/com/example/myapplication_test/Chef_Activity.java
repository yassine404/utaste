package com.example.myapplication_test;

import static com.example.myapplication_test.backend.recipemanager.IngredientManager.ingredients;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.MenuItem;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication_test.backend.recipemanager.Ingredient;
import com.example.myapplication_test.backend.recipemanager.IngredientManager;
import com.example.myapplication_test.backend.recipemanager.RecipeManager;
import com.example.myapplication_test.backend.usermanager.User;
import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Chef_Activity extends AppCompatActivity {
    User user =SessionManager.currentUser;
    IngredientsAdapter adapter;
    HashMap<Integer, Integer> quantitiesMap = new HashMap<>();

    private static final int REQUEST_CODE_SCAN = 101;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chef);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbarC);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        Button btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(view -> {
            Intent intent = new Intent(Chef_Activity.this,Login_Activity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        Button btnChangePassword = findViewById(R.id.btnChangePassword);
        btnChangePassword.setOnClickListener(view -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Changer le mot de passe");

            final EditText input = new EditText(this);
            input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            builder.setView(input);

            builder.setPositiveButton("Valider", (dialog, which) -> {
                String newPassword = input.getText().toString().trim();
                if (newPassword.isEmpty()) {
                    Toast.makeText(this, "Le mot de passe ne peut pas être vide", Toast.LENGTH_SHORT).show();
                    return;
                }
                // Appelle la méthode pour changer le mot de passe (backend ou local)
                user.changePass(this, newPassword);
            });

            builder.setNegativeButton("Annuler", (dialog, which) -> dialog.cancel());

            builder.show();
        });

        findViewById(R.id.btnManageRecipe).setOnClickListener(
                v -> startActivity(new Intent(this, RecipeListActivity.class))
        );

        RecyclerView rvIngredients = findViewById(R.id.rvIngredientList);
        rvIngredients.setLayoutManager(new LinearLayoutManager(this));




        List<Ingredient> ingredientList = IngredientManager.getAllIngredients();
        HashMap<Integer, Integer> quantitiesMap = new HashMap<>(); // récupère ou initialise les quantités

        adapter = new IngredientsAdapter(new ArrayList<>(ingredientList), quantitiesMap, false,new IngredientsAdapter.Listener(){
            @Override
            public void onDelete(Ingredient ingredient) {
                int id = ingredient.getId();
                if (!RecipeManager.isIngredientUsed(id)) {
                    IngredientManager.deleteIngredient(Chef_Activity.this, ingredient);
                    adapter.setIngredients(IngredientManager.getAllIngredients(), quantitiesMap);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(Chef_Activity.this, "Ingrédient supprimé", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(Chef_Activity.this, "Impossible de supprimer : ingrédient utilisé dans une recette", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onEdit(Ingredient ingredient) { }

            @Override
            public void onItemClick(Ingredient ingredient) { }
        });


        Button addIngredient = findViewById(R.id.btnAddIngredient);
        addIngredient.setOnClickListener(v -> {
            // Ouvre le scanner ZXing
            ScanOptions options = new ScanOptions();
            options.setPrompt("Scanner un code-barres ou QR");
            options.setBeepEnabled(true);
            options.setOrientationLocked(true);
            options.setBarcodeImageEnabled(true);
            options.setDesiredBarcodeFormats(ScanOptions.ALL_CODE_TYPES);
            scanLauncher.launch(options);
        });




        rvIngredients.setAdapter(adapter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    private final ActivityResultLauncher<ScanOptions> scanLauncher = registerForActivityResult(new ScanContract(), result -> {
        if(result.getContents() != null) {
            String scannedCode = result.getContents();

            // Vérifie si ingrédient existe déjà
            Ingredient existing = IngredientManager.getIngredientByBarcode(scannedCode);
            if (existing != null) {
                Toast.makeText(this, "Ingrédient existe déjà : " + existing.getName(), Toast.LENGTH_SHORT).show();
            } else {
                // Ouvre un dialogue pour saisir un titre
                showAddIngredientDialog(scannedCode);
            }
        }
    });
    private void showAddIngredientDialog(String barcode) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Ajouter un ingrédient");

        final EditText input = new EditText(this);
        input.setHint("Nom de l'ingrédient");
        builder.setView(input);

        builder.setPositiveButton("Valider", (dialog, which) -> {
            String name = input.getText().toString().trim();
            if (!name.isEmpty()) {
                IngredientManager.addIngredient(this, name, barcode);
                Toast.makeText(this, "Ingrédient ajouté : " + name, Toast.LENGTH_SHORT).show();
                // Mets à jour la liste si besoin
                adapter.setIngredients(IngredientManager.getAllIngredients(), quantitiesMap);
                adapter.notifyDataSetChanged();
            } else {
                Toast.makeText(this, "Le nom de l'ingrédient ne peut pas être vide", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Annuler", (dialog, which) -> dialog.dismiss());
        builder.show();
    }

}