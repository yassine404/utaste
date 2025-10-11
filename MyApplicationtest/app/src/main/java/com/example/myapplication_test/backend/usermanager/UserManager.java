package com.example.myapplication_test.backend.usermanager;


import com.example.myapplication_test.backend.usermanager.users.Admin;
import com.example.myapplication_test.backend.usermanager.users.Chef;
import com.example.myapplication_test.backend.usermanager.users.Waiter;

import java.util.ArrayList;
import java.util.List;
import android.util.Log;

public class UserManager
{    

    public static List<User> users = new ArrayList<>();
    public static int new_id = 0;
    private UserManager() {} //ensures singleton logic


    public static User authenticate(String email, String pass)
    {
        for (User u : users)
        {
            if (u.getEmail().equals(email))
            {
                if (u.passMatch(pass))
                {
                    return u;
                }
                return null; //For more security, we simply say AUTHENTICATION FAILED, without explicitly revealing why
            }
        }
        return null; //For more security, we simply say AUTHENTICATION FAILED, without explicitly revealing why
    }

    public static void addUser(String name, String pass, String email, Role role)
    {
        switch (role)
        {
            case ADMIN -> users.add(new Admin(name, pass, email));
            case CHEF -> users.add(new Chef(name, pass, email));
            case WAITER -> users.add(new Waiter(name, pass, email));
        }
        Log.d("UserManager", "addUser called, users size: " + users.size());
    }

    public static void deleteUser(User u) // O(n)
    {
        users.remove(u);
        Log.d("UserManager", "deleteUser called, users size: " + users.size());
    }

    public static User getUserById(int id)
    {
        for (User u : users)
        {
            if (u.getId() == id)
            {
                return u;
            }
        }
        return null;
    }

    public static List<User> getAllUsers()
    {
        Log.d("UserManager", "getAllUsers called, users size: " + users.size());return users;
    }

}