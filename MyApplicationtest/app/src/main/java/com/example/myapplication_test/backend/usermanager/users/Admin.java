package com.example.myapplication_test.backend.usermanager.users;
import com.example.myapplication_test.backend.usermanager.*;



public class Admin extends User
{
    public Admin(String name, String pass, String email)
    {
        super(name, pass, email, Role.ADMIN);
    }
}
