package com.example.myapplication_test;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication_test.backend.database.DBHandler;
import com.example.myapplication_test.backend.recipemanager.IngredientManager;
import com.example.myapplication_test.backend.recipemanager.RecipeManager;
import com.example.myapplication_test.backend.salesmanager.SalesManager;
import com.example.myapplication_test.backend.usermanager.Role;
import com.example.myapplication_test.backend.usermanager.User;
import com.example.myapplication_test.backend.usermanager.UserManager;

public class Login_Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        IngredientManager.loadIngredientsFromDB(this);
        RecipeManager.loadRecipesFromDB(this);
        UserManager.loadUsersFromDB(this);
        SalesManager.loadSalesFromDB(this);
     if (UserManager.getAllUsers().isEmpty()) { //default accounts if database is empty or reset
         UserManager.addUser(this, "admin", "admin-pwd", "admin@example.com", Role.ADMIN);
         UserManager.addUser(this, "chef", "chef-pwd", "chef@example.com", Role.CHEF);
         UserManager.addUser(this, "waiter1", "waiter-pwd", "waiter1@example.com", Role.WAITER);
         UserManager.addUser(this, "waiter2", "waiter-pwd", "waiter2@example.com", Role.WAITER);
      }


        EditText Temail = findViewById(R.id.email);
        EditText Tpassword = findViewById(R.id.pwd);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"})
        TextView Terreur = findViewById(R.id.erreur);

        Button btnCnx = findViewById(R.id.cnx);

        btnCnx.setOnClickListener(
                view -> {
                    String email = Temail.getText().toString().trim();
                    String password = Tpassword.getText().toString().trim();

                    if (email.isEmpty() || password.isEmpty()) {
                        Terreur.setText("veuillez remplir tous les champs");
                        Terreur.setVisibility(TextView.VISIBLE);
                    }
                    else {
                        User authenticatedUser = UserManager.authenticate(email,password);
                        Role role = getRoleForCredentials(email,password);
                        if(role == null) {
                            Terreur.setText("email or password incorrect");
                            Terreur.setVisibility(TextView.VISIBLE);
                        } else{
                            SessionManager.currentUser = authenticatedUser;
                            if(role == Role.ADMIN) {
                                startActivity(new Intent(this, Admin_Activity.class));
                            } else if(role == Role.CHEF) {
                                startActivity(new Intent(this, Chef_Activity.class));
                            } else if(role == Role.WAITER) {
                                startActivity(new Intent(this, Waiter_Activity.class));
                            }
                        }
                    }
                }
        );



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private Role getRoleForCredentials(String email, String password) {
        return UserManager.authenticate(email, password) != null ? UserManager.authenticate(email, password).getRole() : null;
    }

}