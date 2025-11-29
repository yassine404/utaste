package com.example.myapplication_test;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication_test.backend.recipemanager.Ingredient;
import java.util.HashMap;
import java.util.List;

public class IngredientsAdapter extends RecyclerView.Adapter<IngredientsAdapter.ViewHolder> {

    public interface Listener {
        void onEdit(Ingredient ingredient);
        void onDelete(Ingredient ingredient);
        void onItemClick(Ingredient ingredient);
    }

    private List<Ingredient> ingredients;
    private HashMap<Integer, Integer> quantitiesMap; // Map pour stocker les quantités
    private final Listener listener;
    private boolean showEditAndQuantity;

    public IngredientsAdapter(List<Ingredient> ingredients, HashMap<Integer, Integer> quantitiesMap, boolean showEditAndQuantity, Listener listener) {
        this.ingredients = ingredients;
        this.quantitiesMap = quantitiesMap;
        this.listener = listener;
        this.showEditAndQuantity = showEditAndQuantity;
    }

    @Override
    @NonNull
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ingredient, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Ingredient ingredient = ingredients.get(position);

        // Récupérer la quantité depuis la map
        int quantity = quantitiesMap.getOrDefault(ingredient.getId(), 0);

        holder.tvTitle.setText(ingredient.getName());
        holder.tvQuantity.setText(quantity + "%");
        holder.btnEdit.setOnClickListener(v -> listener.onEdit(ingredient));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(ingredient));
        holder.itemView.setOnClickListener(v -> listener.onItemClick(ingredient));

        if (showEditAndQuantity) {
            holder.btnEdit.setVisibility(View.VISIBLE);
            holder.tvQuantity.setVisibility(View.VISIBLE);
        } else {
            holder.btnEdit.setVisibility(View.GONE);
            holder.tvQuantity.setVisibility(View.GONE);
        }

        // Bouton Info nutritionnelle
        holder.btnInfo.setOnClickListener(v -> {
            new Thread(() -> {
                double[] facts = ingredient.getNutritionalFacts();
                String message =
                        "Énergie : " + String.format("%.2f", facts[0]) + " kj"
                                + "\nLipides : " + String.format("%.2f", facts[1]) + " g"
                                + "\nGlucides : " + String.format("%.2f", facts[2]) + " g"
                                + "\nSucres : " + String.format("%.2f", facts[3]) + " g"
                                + "\nProtéines : " + String.format("%.2f", facts[4]) + " g"
                                + "\nQuantité : " + String.format("%.2f", facts[5]);

                android.os.Handler mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
                mainHandler.post(() -> {
                    new android.app.AlertDialog.Builder(v.getContext())
                            .setTitle("Infos nutritionnelles")
                            .setMessage(message)
                            .setPositiveButton("Fermer", null)
                            .show();
                });
            }).start();
        });
    }

    @Override
    public int getItemCount() {
        return ingredients.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvQuantity;
        Button btnEdit, btnDelete, btnInfo;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvIngredientTitle);
            tvQuantity = itemView.findViewById(R.id.tvIngredientQuantity);
            btnEdit = itemView.findViewById(R.id.btnEditIngredient);
            btnDelete = itemView.findViewById(R.id.btnDeleteIngredient);
            btnInfo = itemView.findViewById(R.id.btnIngredientInfo);
        }
    }

    public void setIngredients(List<Ingredient> newIngredients, HashMap<Integer, Integer> newQuantitiesMap) {
        this.ingredients = newIngredients;
        this.quantitiesMap = newQuantitiesMap;
    }
}
