package com.example.myapplication_test;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.recyclerview.widget.RecyclerView;

public class LocalImageAdapter extends RecyclerView.Adapter<LocalImageAdapter.ViewHolder> {

    private int[] imageResIds;
    private Context context;
    private OnImageClickListener listener;

    public interface OnImageClickListener {
        void onImageClick(int resId);
    }

    public LocalImageAdapter(Context context, int[] imageResIds, OnImageClickListener listener){
        this.context = context;
        this.imageResIds = imageResIds;
        this.listener = listener;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        View view = LayoutInflater.from(context).inflate(R.layout.image_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position){
        holder.imageView.setImageResource(imageResIds[position]);
        holder.imageView.setOnClickListener(v -> {
            if(listener != null) listener.onImageClick(imageResIds[position]);
        });
    }

    @Override
    public int getItemCount(){
        return imageResIds.length;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        ViewHolder(View itemView){
            super(itemView);
            imageView = itemView.findViewById(R.id.imageView);
        }
    }
}
