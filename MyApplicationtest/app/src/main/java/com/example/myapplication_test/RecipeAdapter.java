package com.example.myapplication_test;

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
import java.util.List;

public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.ViewHolder> {

    public interface Listener {
        void onEdit(Recipe recipe);
        void onDelete(Recipe recipe);
        void onIngredientsClick(Recipe recipe);
        void onBilanClik(Recipe recipe);
    }

    private final List<Recipe> recipeList;
    private final Listener listener;

    public RecipeAdapter(List<Recipe> recipeList, Listener listener) {
        this.recipeList = recipeList;
        this.listener = listener;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_recipe, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Recipe recipe = recipeList.get(position);
        holder.tvName.setText(recipe.getName());

        // CORRECTION : Utiliser getImage() au lieu de getIngredientsReference()
        String imagePath = recipe.getImage(); // Utiliser la méthode getImage()

        if (imagePath != null && !imagePath.isEmpty()) {
            try {
                holder.ivImage.setImageURI(Uri.parse(imagePath));
            } catch (Exception e) {
                // En cas d'erreur, afficher image par défaut
                holder.ivImage.setImageResource(R.drawable.uottawa_logo);
            }
        } else {
            // Pas d'image, afficher image par défaut
            holder.ivImage.setImageResource(R.drawable.uottawa_logo);
        }

        holder.btnEdit.setOnClickListener(v -> listener.onEdit(recipe));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(recipe));
        holder.btnIngredients.setOnClickListener(v -> listener.onIngredientsClick(recipe));
        holder.btnBilan.setOnClickListener(v -> {listener.onBilanClik(recipe);});
    }

    @Override
    public int getItemCount() {
        return recipeList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName;
        ImageView ivImage;
        Button btnEdit, btnDelete, btnIngredients, btnBilan;

        public ViewHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvRecipeName);
            ivImage = itemView.findViewById(R.id.ivRecipeImage);
            btnEdit = itemView.findViewById(R.id.btnEditRecipe);
            btnDelete = itemView.findViewById(R.id.btnDeleteRecipe);
            btnIngredients = itemView.findViewById(R.id.btnIngredients);
            btnBilan = itemView.findViewById(R.id.btnBilan);
        }
    }
}
