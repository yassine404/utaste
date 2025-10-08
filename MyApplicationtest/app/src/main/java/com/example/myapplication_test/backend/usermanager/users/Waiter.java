package com.example.myapplication_test.backend.usermanager.users;
import com.example.myapplication_test.backend.usermanager.*;



public class Waiter extends User
{
    public Waiter(String name, String pass, String email)
    {
        super(name, pass, email, Role.WAITER);
    }
}
