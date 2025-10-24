package com.example.myapplication_test;
import android.Manifest;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import android.os.Build;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.myapplication_test.backend.testfron.Recipe;
import com.example.myapplication_test.backend.testfron.RecipeManager;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

public class EditRecipeActivity extends AppCompatActivity {

    private EditText etName, etDescription;
    private ImageView ivImage;
    private Recipe currentRecipe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_recipe);

        etName = findViewById(R.id.etRecipeName);
        etDescription = findViewById(R.id.etRecipeDescription);
        ivImage = findViewById(R.id.ivRecipeImage);
        ivImage.setOnClickListener(v -> {
           selectImageWithPermission();
        });



        String recipeName = getIntent().getStringExtra("recipeName");
        if (recipeName != null) {
            currentRecipe = RecipeManager.getRecipeByName(recipeName);
            if (currentRecipe != null) {
                etName.setText(currentRecipe.getName());
                etDescription.setText(currentRecipe.getDescription());
                String uriStr = currentRecipe.getImageUri();
                if (uriStr != null && (uriStr.startsWith("content://") || uriStr.startsWith("file://"))) {
                    Toast.makeText(this, "Image URI: " + uriStr, Toast.LENGTH_SHORT).show();

                    try {
                        ivImage.setImageURI(Uri.parse(uriStr));
                    } catch (Exception e) {
                        Toast.makeText(this, "Erreur image: " + e.getMessage(), Toast.LENGTH_LONG).show();
                        ivImage.setImageResource(currentRecipe.getImageResId());
                    }
                } else {
                    ivImage.setImageResource(currentRecipe.getImageResId());
                }

            }
        }

        Button btnSave = findViewById(R.id.btnSaveRecipe);
        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String desc = etDescription.getText().toString().trim();

            if (name.isEmpty()) {
                etName.setError("Le nom est obligatoire");
                return;
            }

            Recipe existing = RecipeManager.getRecipeByName(name);
            if (existing != null && (currentRecipe == null || !existing.getName().equals(currentRecipe.getName()))) {
                etName.setError("Ce nom existe déjà");
                return;
            }

            if (currentRecipe != null) {
                currentRecipe.setName(name);
                currentRecipe.setDescription(desc);
            } else {
                currentRecipe = new Recipe(name, desc, R.drawable.uottawa_logo);
                if (ivImage.getTag() != null) {
                    currentRecipe.setImageUri(ivImage.getTag().toString());
                }
                RecipeManager.addRecipe(currentRecipe);
            }

            Intent result = new Intent();
            result.putExtra("newRecipeName", currentRecipe.getName());
            setResult(RESULT_OK, result);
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
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 200 && resultCode == RESULT_OK && data != null) {
            Uri selectedImage = data.getData();
            try {
                InputStream in = getContentResolver().openInputStream(selectedImage);
                File outFile = new File(getFilesDir(), "image_" + System.currentTimeMillis() + ".jpg");
                OutputStream out = new FileOutputStream(outFile);
                byte[] buf = new byte[1024];
                int len;
                while ((len = in.read(buf)) > 0) out.write(buf, 0, len);
                in.close();
                out.close();

                Uri localImageUri = Uri.fromFile(outFile);

                ivImage.setImageURI(localImageUri);
                ivImage.setTag(localImageUri.toString());
                if (currentRecipe != null) {
                    currentRecipe.setImageUri(localImageUri.toString());
                }
            } catch (Exception e) {
                Toast.makeText(this, "Erreur copie image: " + e.getMessage(), Toast.LENGTH_LONG).show();
                ivImage.setImageResource(R.drawable.ic_launcher_background);
            }
        }
    }

        private void selectImageWithPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, 1000);
            } else {
                openImageSelector();
            }
        } else {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 1000);
            } else {
                openImageSelector();
            }
        }
    }




    private void openImageSelector() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("image/*");
        startActivityForResult(intent, 200);
    }



}
