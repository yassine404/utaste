package com.example.myapplication_test.backend.usermanager.users;
import com.example.myapplication_test.backend.usermanager.*;



public class Chef extends User
{
    public Chef(String name, String pass, String email)
    {
        super(name, pass, email, Role.CHEF);
    }
}
