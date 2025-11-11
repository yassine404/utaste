package com.example.myapplication_test;



import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class NutritionSummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_nutrition_summary);

        RecyclerView rvNutrition = findViewById(R.id.rvNutrition);
        rvNutrition.setLayoutManager(new LinearLayoutManager(this));

        // Récupérer la liste de double passée depuis l'intent
        List<Double> nutritionValues = (List<Double>) getIntent().getSerializableExtra("nutrition_values");

        NutritionAdapter adapter = new NutritionAdapter(nutritionValues);
        rvNutrition.setAdapter(adapter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}