package com.example.myapplication_test;

import android.app.AlertDialog;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication_test.backend.recipemanager.Recipe;
import com.example.myapplication_test.backend.recipemanager.RecipeManager;
import java.util.List;

public class SalesRecipeAdapter extends RecyclerView.Adapter<SalesRecipeAdapter.ViewHolder> {
    private final List<Recipe> recipeList;

    public SalesRecipeAdapter(List<Recipe> recipeList) {
        this.recipeList = recipeList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sales_recipe, parent, false);
        return new ViewHolder(v);
    }


    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Recipe recipe = recipeList.get(position);
        holder.tvTitle.setText(recipe.getName());
        holder.tvCalories.setText("Description   : " + recipe.getDescription());

        // Option 1 : Affichage par URI
        String imagePath = recipe.getImage();
        if (imagePath != null && !imagePath.isEmpty()) {
            try {
                holder.imgRecipe.setImageURI(Uri.parse(imagePath));
            } catch (Exception e) {
                holder.imgRecipe.setImageResource(R.drawable.ic_launcher_background);
            }
        } else {
            holder.imgRecipe.setImageResource(R.drawable.ic_launcher_background);
        }

        holder.btnBilan.setOnClickListener(v -> {
            new Thread(() -> {
                double[] bilan = RecipeManager.getBilanOfRecipe(recipe.getId());
                String message = "Énergie : " + String.format("%.2f", bilan[0]) + " kcal"
                        + "\nLipides : " + String.format("%.2f", bilan[1]) + " g"
                        + "\nGlucides : " + String.format("%.2f", bilan[2]) + " g"
                        + "\nSucres : " + String.format("%.2f", bilan[3]) + " g"
                        + "\nProtéines : " + String.format("%.2f", bilan[4]) + " g";

                android.os.Handler mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
                mainHandler.post(() -> {
                    new AlertDialog.Builder(v.getContext())
                            .setTitle("Bilan nutritionnel de la recette")
                            .setMessage(message)
                            .setPositiveButton("Fermer", null)
                            .show();
                });
            }).start();

        });

    }


    @Override
    public int getItemCount() {
        return recipeList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgRecipe;
        TextView tvTitle, tvCalories;
        Button btnBilan;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgRecipe = itemView.findViewById(R.id.imgSalesRecipe);
            tvTitle = itemView.findViewById(R.id.tvSalesRecipeTitle);
            tvCalories = itemView.findViewById(R.id.tvSalesRecipeCalories);
            btnBilan = itemView.findViewById(R.id.btnSalesRecipeBilan);
        }
    }


}
