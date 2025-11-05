package com.example.myapplication_test;

import static com.example.myapplication_test.backend.usermanager.UserManager.addUser;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication_test.backend.database.DBHandler;
import com.example.myapplication_test.backend.usermanager.Role;
import com.example.myapplication_test.backend.usermanager.User;
import com.example.myapplication_test.backend.usermanager.UserManager;

import java.util.List;


public class Admin_Activity extends AppCompatActivity {

    private static final int REQUEST_CODE_EDIT_SERVER = 1;
    private  List<User> users ;
    private ServerAdapter adapter;
    

    private Context this_context = this;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin);


        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbarA);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);



        users = UserManager.getAllUsers();

        RecyclerView recyclerView = findViewById(R.id.rvServers);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        Log.d("DEBUG", "Serveur list size: " + users.size());

        adapter = new ServerAdapter(users, new ServerAdapter.OnServerActionListener() {
            @Override
            public void onEdit(User user, int position) {
                Intent intent = new Intent(Admin_Activity.this,EditServeurActivity.class);
                intent.putExtra("email", user.getEmail());
                intent.putExtra("name", user.getName());
                intent.putExtra("role", user.getRole());
                intent.putExtra("position", position);
                startActivityForResult(intent,REQUEST_CODE_EDIT_SERVER);
           }

            @Override
            public void onDelete(User user, int position) {
                UserManager.deleteUser(this_context, user);
                users.remove(user);
                adapter.notifyDataSetChanged();

            }
        });

        Button btnAdd = findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(view -> {
            Intent intent = new Intent(this,EditServeurActivity.class);
            startActivityForResult(intent,REQUEST_CODE_EDIT_SERVER );
        });


        recyclerView.setAdapter(adapter);

        Button btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(view -> {
            Intent intent = new Intent(Admin_Activity.this,Login_Activity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
        // AJOUT : Bouton de reset de la base de données
        Button btnReset = findViewById(R.id.btnrest);
        btnReset.setOnClickListener(view -> {
            // Dialogue de confirmation
            new AlertDialog.Builder(this)
                    .setTitle("Réinitialiser la base de données")
                    .setMessage("⚠️ ATTENTION : Cette action est IRRÉVERSIBLE !\n\nToutes les données seront supprimées :\n• Utilisateurs\n• Recettes\n• Ingrédients\n\nVoulez-vous continuer ?")
                    .setPositiveButton("Oui, supprimer", (dialog, which) -> {
                        // CORRECTION : Obtenir l'instance puis appeler la méthode
                        DBHandler db = DBHandler.getInstance(this);
                        db.deleteENTIREDatabase(this);

                        // Toast pour informer l'utilisateur
                        Toast.makeText(this, "Base de données réinitialisée. Redémarrage...", Toast.LENGTH_LONG).show();

                        // Redémarrer l'application
                        Intent intent = new Intent(Admin_Activity.this, Login_Activity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();

                        // Forcer la fermeture pour réinitialiser toutes les variables statiques
                        System.exit(0);
                    })
                    .setNegativeButton("Annuler", null)
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .show();
        });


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
        if (requestCode == Admin_Activity.REQUEST_CODE_EDIT_SERVER && resultCode == RESULT_OK) {
            String email = data.getStringExtra("email");
            String name = data.getStringExtra("name");
            String password = data.getStringExtra("password");
            Role role=(Role) data.getSerializableExtra("role");
            int position = data.getIntExtra("position", -1);

            // Ajouter le nouveau serveur à la liste et mettre à jour l’affichage
            if (position == -1) {
                assert role != null;
                addUser(this, name,password,email,role);

                Log.d("Admin_Activity", "onActivityResult - avant clear users taille: " + users.size());

                Log.d("Admin_Activity", "onActivityResult - après clear + addAll users taille: " + users.size());
                adapter.notifyDataSetChanged();

            }else {
                User user = users.get(position);
                user.changeName(this, name);
                user.changeEmail(this, email);
                if (password != null && !password.isEmpty()) {
                    user.changePass(this, password);
                }
            }
                adapter.notifyItemChanged(position);
            }

        }
    }

