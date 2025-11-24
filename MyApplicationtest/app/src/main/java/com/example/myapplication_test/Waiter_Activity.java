package com.example.myapplication_test;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication_test.backend.usermanager.User;

public class Waiter_Activity extends AppCompatActivity {
    User user =SessionManager.currentUser;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_waiter);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbarW);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        Button btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(view -> {
            Intent intent = new Intent(Waiter_Activity.this,Login_Activity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        Button btnChangePassword = findViewById(R.id.btnChangePassword);
        btnChangePassword.setOnClickListener(view -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Changer le mot de passe");

            final EditText input = new EditText(this);
            input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            builder.setView(input);

            builder.setPositiveButton("Valider", (dialog, which) -> {
                String newPassword = input.getText().toString().trim();
                if (newPassword.isEmpty()) {
                    Toast.makeText(this, "Le mot de passe ne peut pas être vide", Toast.LENGTH_SHORT).show();
                    return;
                }
                // Appelle la méthode pour changer le mot de passe (backend ou local)
                user.changePass(this, newPassword);
            });

            builder.setNegativeButton("Annuler", (dialog, which) -> dialog.cancel());

            builder.show();
        });

        Button btnVoirRecettes = findViewById(R.id.btnViewRecipes);
        btnVoirRecettes.setOnClickListener(v -> {
            Intent intent = new Intent(Waiter_Activity.this, SalesActivity.class);
            startActivity(intent);
        });

        Button btnRecordSale = findViewById(R.id.btnRecordSale);
        btnRecordSale.setOnClickListener(v -> {
            Intent intent = new Intent(Waiter_Activity.this, RecordSaleActivity.class);
            startActivity(intent);
        });

        Button btnBilanVentes = findViewById(R.id.btnSalesSummary);
        btnBilanVentes.setOnClickListener(v -> {
            Intent intent = new Intent(Waiter_Activity.this, SalesSummaryActivity.class);
            startActivity(intent);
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