package com.example.myapplication_test;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication_test.backend.testfron.Recipe;
import com.example.myapplication_test.backend.testfron.RecipeManager;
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

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbarR);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        recyclerView = findViewById(R.id.rvRecipes);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        recipes = RecipeManager.getAllRecipes();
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
                intent.putExtra("recipeName", recipe.getName());
                startActivity(intent);
            }
        });


        recyclerView.setAdapter(adapter);

        Button btnAddRecipe = findViewById(R.id.btnAddRecipe);
        btnAddRecipe.setOnClickListener(view -> {
            Intent intent = new Intent(this, EditRecipeActivity.class);
            startActivityForResult(intent, REQUEST_CODE_ADD_RECIPE);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v,insets) -> {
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
        intent.putExtra("recipeName", recipe.getName());
        startActivityForResult(intent, REQUEST_CODE_ADD_RECIPE);
    }

    private void onDeleteRecipe(Recipe recipe) {
        RecipeManager.deleteRecipe(recipe.getName());
        recipes.remove(recipe);
        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_ADD_RECIPE && resultCode == RESULT_OK) {
            recipes.clear();
            recipes.addAll(RecipeManager.getAllRecipes());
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
