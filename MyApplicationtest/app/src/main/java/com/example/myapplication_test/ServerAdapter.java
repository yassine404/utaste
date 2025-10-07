package com.example.myapplication_test;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ServerAdapter extends RecyclerView.Adapter<ServerAdapter.ServerViewHolder> {
    private List<Serveur> serveurs;
    private OnServerActionListener listener;
    public interface OnServerActionListener {
        void onEdit(Serveur serveur,int position);
        void onDelete(Serveur serveur);
    }

    public  ServerAdapter(List<Serveur> serveurs, OnServerActionListener listener){
        this.serveurs = serveurs;
        this.listener = listener;
    }


    @NonNull
    @Override
    public ServerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_server, parent, false);
        return new ServerViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ServerAdapter.ServerViewHolder holder, int position) {
        Serveur s = serveurs.get(position);
        Log.d("ServerAdapter", "Item position " + position + ", email: " + s.getEmail());
        holder.tvEmail.setText(s.getEmail());
        holder.btnEdit.setOnClickListener(v -> listener.onEdit(s, holder.getBindingAdapterPosition()));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(s));
    }

    @Override
    public int getItemCount() {
        return serveurs.size();
    }

    static class ServerViewHolder extends RecyclerView.ViewHolder {
        TextView tvEmail;
        Button btnEdit, btnDelete;

        ServerViewHolder(View itemView) {
            super(itemView);
            tvEmail = itemView.findViewById(R.id.tvEmail);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
