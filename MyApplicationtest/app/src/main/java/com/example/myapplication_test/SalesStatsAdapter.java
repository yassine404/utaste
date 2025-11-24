package com.example.myapplication_test;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication_test.backend.salemanager.RecipeSalesStats;
import java.util.List;

public class SalesStatsAdapter extends RecyclerView.Adapter<SalesStatsAdapter.ViewHolder> {
    private final List<RecipeSalesStats> statsList;

    public SalesStatsAdapter(List<RecipeSalesStats> statsList) {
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
        RecipeSalesStats stat = statsList.get(position);
        holder.tvRecipe.setText(stat.getRecipe().getName());
        holder.tvCount.setText("Ventes : " + stat.getSalesCount());
        holder.tvAvgRating.setText("Note moyenne : " + String.format("%.2f", stat.getAverageRating()));
    }

    @Override
    public int getItemCount() {
        return statsList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvRecipe, tvCount, tvAvgRating;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRecipe = itemView.findViewById(R.id.tvRecipeName);
            tvCount = itemView.findViewById(R.id.tvSalesCount);
            tvAvgRating = itemView.findViewById(R.id.tvAverageRating);
        }
    }
}
