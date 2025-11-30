package com.example.myapplication_test;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication_test.backend.recipemanager.Recipe;
import com.example.myapplication_test.backend.recipemanager.RecipeManager;
import com.example.myapplication_test.backend.salesmanager.Sale;
import com.example.myapplication_test.backend.salesmanager.SalesManager;
import com.example.myapplication_test.backend.usermanager.users.Waiter;

import java.util.List;

public class RecordSaleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_record_sale);


        // Barre de recherche
        AutoCompleteTextView actvRecipeSearch = findViewById(R.id.actvRecipeSearch);
        List<Recipe> recipes = RecipeManager.getAllRecipes();
        String[] recipeNames = recipes.stream().map(Recipe::getName).toArray(String[]::new);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, recipeNames);
        actvRecipeSearch.setAdapter(adapter);

        // Feedback texte
        EditText etFeedback = findViewById(R.id.etSaleFeedback);

        // Rating bar
        RatingBar ratingBar = findViewById(R.id.saleRatingBar);

        // Bouton valider
        Button btnSubmit = findViewById(R.id.btnSubmitSale);

        btnSubmit.setOnClickListener(v -> {
            String recipeName = actvRecipeSearch.getText().toString().trim();
            Recipe recipe = recipes.stream().filter(r -> r.getName().equals(recipeName)).findFirst().orElse(null);

            if (recipe == null) {
                actvRecipeSearch.setError("Recette non trouvée");
                return;
            }

            String feedback = etFeedback.getText().toString().trim();
            double rating = Math.round(ratingBar.getRating());

            Waiter currentWaiter = (Waiter) SessionManager.currentUser; // Cast si vérifié

            Sale sale = new Sale(recipe.getId(), rating, feedback);
            SalesManager.addSale(this, recipe.getId(), rating, feedback);

            Toast.makeText(this, "Vente enregistrée !", Toast.LENGTH_SHORT).show();
            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}