package com.example.myapplication_test;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;


public class Admin_Activity extends AppCompatActivity {

    private static final int REQUEST_CODE_EDIT_SERVER = 1;
    private  List<Serveur> serveurs ;
    private ServerAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin);


        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbarA);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);



        serveurs = backend.getAllusers(); // méthode qui récupère la liste depuis le serveur

        RecyclerView recyclerView = findViewById(R.id.rvServers);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        Log.d("DEBUG", "Serveur list size: " + serveurs.size());

        adapter = new ServerAdapter(serveurs, new ServerAdapter.OnServerActionListener() {
            @Override
            public void onEdit(Serveur serveur, int position) {
                Intent intent = new Intent(Admin_Activity.this,EditServeurActivity.class);
                intent.putExtra("email", serveur.getEmail());
                intent.putExtra("position", position);
                startActivityForResult(intent,REQUEST_CODE_EDIT_SERVER);
            }

            @Override
            public void onDelete(Serveur serveur) {
                Toast.makeText(Admin_Activity.this, "delete" + serveur.getEmail(), Toast.LENGTH_SHORT).show();
            }
        });

        Button btnAdd = findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(view -> {
            Intent intent = new Intent(this,EditServeurActivity.class);
            startActivityForResult(intent,REQUEST_CODE_EDIT_SERVER );
        });


        recyclerView.setAdapter(adapter);



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
        finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_EDIT_SERVER && resultCode == RESULT_OK) {
            String email = data.getStringExtra("email");
            String name = data.getStringExtra("name");
            String password = data.getStringExtra("password");
            int position = data.getIntExtra("position", -1);

            // Ajouter le nouveau serveur à la liste et mettre à jour l’affichage
            if (position == -1) {
                serveurs.add(new Serveur(email));
                adapter.notifyItemInserted(serveurs.size() - 1);

                //backend.UserManager.addUser(name,pass,email,role);
            }else {
                serveurs.set(position, new Serveur(email));
                adapter.notifyItemChanged(position);
            }

        }
    }

}