package com.example.myapplication_test;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication_test.backend.recipemanager.Recipe;
import java.util.List;
import java.util.Map;

public class SalesStatsAdapter extends RecyclerView.Adapter<SalesStatsAdapter.ViewHolder> {

    private final List<Map.Entry<Recipe, double[]>> statsList;

    public SalesStatsAdapter(List<Map.Entry<Recipe, double[]>> statsList) {
        this.statsList = statsList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sales_stats, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Map.Entry<Recipe, double[]> entry = statsList.get(position);
        Recipe recipe = entry.getKey();
        double[] values = entry.getValue();

        holder.tvRecipe.setText(recipe.getName());
        holder.tvCount.setText("Ventes : " + (int)values[0]);
        holder.tvAvgRating.setText("Note moyenne : " + String.format("%.2f", values[1]));

        // Pour l'image: soit URI, soit drawable selon comment les images sont stockées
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
    }

    @Override
    public int getItemCount() {
        return statsList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgRecipe;
        TextView tvRecipe, tvCount, tvAvgRating;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgRecipe = itemView.findViewById(R.id.imgRecipe);
            tvRecipe = itemView.findViewById(R.id.tvRecipeName);
            tvCount = itemView.findViewById(R.id.tvSalesCount);
            tvAvgRating = itemView.findViewById(R.id.tvAverageRating);
        }
    }
}
