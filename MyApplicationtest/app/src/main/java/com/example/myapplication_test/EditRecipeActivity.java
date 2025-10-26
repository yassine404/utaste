package com.example.myapplication_test;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication_test.backend.recipemanager.Recipe;
import com.example.myapplication_test.backend.recipemanager.RecipeManager;

import java.util.HashMap;

public class EditRecipeActivity extends AppCompatActivity {

    private EditText etName, etDescription;
    private ImageView ivImage;
    private Recipe currentRecipe;
    private String currentImagePath;

    // Banque d'images locales intégrée
    private int[] imageResIds = {
            R.drawable.image1,
            R.drawable.image2,
            R.drawable.image3
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_recipe);

        etName = findViewById(R.id.etRecipeName);
        etDescription = findViewById(R.id.etRecipeDescription);
        ivImage = findViewById(R.id.ivRecipeImage);

        RecyclerView rvImageGallery = findViewById(R.id.rvImageGallery);
        rvImageGallery.setLayoutManager(new GridLayoutManager(this, 3));
        LocalImageAdapter adapter = new LocalImageAdapter(this, imageResIds, resId -> {
            currentImagePath = "android.resource://" + getPackageName() + "/" + resId;
            ivImage.setImageResource(resId);
        });
        rvImageGallery.setAdapter(adapter);

        // Récupérer l'ID de la recette pour édition
        int recipeId = getIntent().getIntExtra("recipeId", -1);

        if (recipeId != -1) {
            currentRecipe = RecipeManager.getRecipeById(recipeId);
            if (currentRecipe != null) {
                etName.setText(currentRecipe.getName());
                etDescription.setText(currentRecipe.getDescription());

                String imagePath = currentRecipe.getImage();
                if (imagePath != null && !imagePath.isEmpty()) {
                    try {
                        Uri uri = Uri.parse(imagePath);
                        ivImage.setImageURI(uri);
                        currentImagePath = imagePath;
                    } catch (Exception e) {
                        ivImage.setImageResource(R.drawable.uottawa_logo);
                    }
                } else {
                    ivImage.setImageResource(R.drawable.uottawa_logo);
                }
            }
        }

        Button btnSave = findViewById(R.id.btnSaveRecipe);
        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String description = etDescription.getText().toString().trim();

            if (name.isEmpty()) {
                etName.setError("Le nom est obligatoire");
                return;
            }

            if (currentRecipe != null) {
                currentRecipe.changeName(this, name);
                currentRecipe.changeDescription(this, description);

                if (currentImagePath != null) {
                    currentRecipe.changeImage(this, currentImagePath);
                }
            } else {
                HashMap<Integer, Integer> emptyIngredients = new HashMap<>();
                String imagePath = (currentImagePath != null) ? currentImagePath : "";

                RecipeManager.addRecipe(this, name, emptyIngredients, imagePath, description);
            }

            setResult(RESULT_OK);
            finish();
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
}
