package com.example.myapplication_test;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication_test.backend.usermanager.Role;

public class EditServeurActivity extends AppCompatActivity {
    String newPassword = null;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_serveur);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbarFe);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        EditText etEmail = findViewById(R.id.etEmail);
        EditText etName = findViewById(R.id.etNom);
        EditText etPwd = findViewById(R.id.etPwd);
        Button btnSave = findViewById(R.id.btnSave);
        RadioGroup rgRole = findViewById(R.id.rgRole);
        Button btnchangepwd = findViewById(R.id.btnChangePassword);

        Intent intent = getIntent();
        int position = intent.getIntExtra("position", -1);
        if (intent != null) {
            String email = intent.getStringExtra("email");
            String nom = intent.getStringExtra("name");
            String password = intent.getStringExtra("password");
            Role role = (Role) intent.getSerializableExtra("role");



            if (email != null) etEmail.setText(email);
            if (nom != null) etName.setText(nom);
            if (password != null) etPwd.setText(password);
            if (role != null) {
                if (role == Role.ADMIN) rgRole.check(R.id.rolea);
                else if (role == Role.CHEF) rgRole.check(R.id.rolec);
                else if (role == Role.WAITER) rgRole.check(R.id.rolew);
            }
        }

        if (position == -1) {

            etPwd.setVisibility(View.VISIBLE);
            btnchangepwd.setVisibility(View.GONE);
        } else {

            etPwd.setVisibility(View.GONE);
            btnchangepwd.setVisibility(View.VISIBLE);

        }

        btnSave.setOnClickListener(view -> {
            String email = etEmail.getText().toString().trim();
            String nom = etName.getText().toString().trim();
            String password = (newPassword != null) ? newPassword : etPwd.getText().toString().trim();
            int checkedId = rgRole.getCheckedRadioButtonId();
            Role role = null;
            if (checkedId == R.id.rolea) {
                role = Role.ADMIN;
            } else if (checkedId == R.id.rolec) {
                role = Role.CHEF;
            } else if (checkedId == R.id.rolew) {
                role = Role.WAITER;
            }
            if (email.isEmpty()) {
                etEmail.setError("Email requis");
                return;
            }
            if (nom.isEmpty()) {
                etName.setError("Nom requis");
                return;
            }
            if (position == -1 && password.isEmpty()) {  // création, mot de passe obligatoire
                etPwd.setError("Mot de passe requis");
                return;
            }

            // Crée un intent pour envoyer les données en retour
            Intent resultIntent = new Intent();
            resultIntent.putExtra("email", email);
            resultIntent.putExtra("name", nom);
            resultIntent.putExtra("password", password);
            resultIntent.putExtra("position", position);
            resultIntent.putExtra("role", role);
            setResult(RESULT_OK, resultIntent);
            finish();
        });

        btnchangepwd.setOnClickListener(view -> {
            // Affiche une boîte de dialogue pour saisir le nouveau mot de passe
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Changer le mot de passe");

            final EditText input = new EditText(this);
            input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            builder.setView(input);

            builder.setPositiveButton("Valider", (dialog, which) -> {
                newPassword = input.getText().toString();

            });
            builder.setNegativeButton("Annuler", (dialog, which) -> dialog.cancel());

            builder.show();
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
}