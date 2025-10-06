package com.example.myapplication_test;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login_Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        EditText Temail = findViewById(R.id.email);
        EditText Tpassword = findViewById(R.id.pwd);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"})
        TextView Terreur = findViewById(R.id.erreur);

        Button btnCnx = findViewById(R.id.cnx);

        btnCnx.setOnClickListener(
                view -> {
                    String email = Temail.getText().toString().trim();
                    String password = Tpassword.getText().toString().trim();
                    String role = getRoleForCredentials(email,password);
                    if (email.isEmpty() || password.isEmpty()) {
                        Terreur.setText("veuillez remplir tous les champs");
                        Terreur.setVisibility(TextView.VISIBLE);
                    }
                    if(role == null) {
                        // afficher erreur
                    } else if(role.equals("Administrateur")) {
                        startActivity(new Intent(this, Admin_Activity.class));
                    } else if(role.equals("ChefCuisinier")) {
                        startActivity(new Intent(this, Chef_Activity.class));
                    } else if(role.equals("Serveur")) {
                        startActivity(new Intent(this, Waiter_Activity.class));
                    }

                }
        );



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private String getRoleForCredentials(String email, String password) {
        if(email.equals("admin@example.com") && password.equals("pass")) return "Administrateur";
        if(email.equals("chef@example.com") && password.equals("pass")) return "ChefCuisinier";
        if(email.equals("serveur@example.com") && password.equals("pass")) return "Serveur";
        return null; // authentification échouée
    }

}