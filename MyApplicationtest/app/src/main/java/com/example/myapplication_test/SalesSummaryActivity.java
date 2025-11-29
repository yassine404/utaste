package com.example.myapplication_test;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication_test.backend.recipemanager.Recipe;
import com.example.myapplication_test.backend.salesmanager.SalesManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SalesSummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sales_summary);

        RecyclerView rvStats = findViewById(R.id.rvSalesStats);

        // Transform Map<Recipe,double[]> to List<Map.Entry<Recipe,double[]>>
        Map<Recipe, double[]> statsMap = SalesManager.getAllSoldRecipes();
        List<Map.Entry<Recipe, double[]>> statsList = new ArrayList<>(statsMap.entrySet());

        SalesStatsAdapter adapter = new SalesStatsAdapter(statsList);

        rvStats.setLayoutManager(new LinearLayoutManager(this));
        rvStats.setAdapter(adapter);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {
                    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                    return insets;
                });
    }
}
