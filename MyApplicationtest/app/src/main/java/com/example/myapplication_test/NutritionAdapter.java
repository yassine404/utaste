package com.example.myapplication_test;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class NutritionAdapter extends RecyclerView.Adapter<NutritionAdapter.ViewHolder> {

    private final String[] labels = {"Energy", "Fat", "Carbohydrates", "Sugars", "Proteins"};
    private final List<Double> values;

    public NutritionAdapter(List<Double> values) {
        this.values = values;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvLabel, tvValue;
        ViewHolder(View itemView) {
            super(itemView);
            tvLabel = itemView.findViewById(R.id.tvLabel);
            tvValue = itemView.findViewById(R.id.tvValue);
        }
    }

    @Override
    public NutritionAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_nutrition, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(NutritionAdapter.ViewHolder holder, int position) {
        holder.tvLabel.setText(labels[position]);
        holder.tvValue.setText(String.valueOf(values.get(position)));
    }

    @Override
    public int getItemCount() {
        return values.size();
    }
}

