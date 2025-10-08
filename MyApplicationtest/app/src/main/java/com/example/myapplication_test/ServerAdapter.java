package com.example.myapplication_test;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication_test.backend.usermanager.User;

import java.util.List;

public class ServerAdapter extends RecyclerView.Adapter<ServerAdapter.ServerViewHolder> {
    private List<User> users;
    private OnServerActionListener listener;
    public interface OnServerActionListener {
        void onEdit(User users,int position);

        void onDelete(User users, int position);
    }

    public  ServerAdapter(List<User> users, OnServerActionListener listener){
        this.users = users;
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
        User s = users.get(position);
        Log.d("ServerAdapter", "Item position " + position + ", email: " + s.getEmail());
        holder.tvEmail.setText(s.getEmail());
        holder.btnEdit.setOnClickListener(v -> listener.onEdit(s, holder.getBindingAdapterPosition()));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(s,holder.getBindingAdapterPosition()));
    }

    @Override
    public int getItemCount() {
        return users.size();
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
