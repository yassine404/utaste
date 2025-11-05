package com.example.myapplication_test.backend.usermanager;
import com.example.myapplication_test.backend.database.DBHandler;


import com.example.myapplication_test.backend.usermanager.users.Admin;
import com.example.myapplication_test.backend.usermanager.users.Chef;
import com.example.myapplication_test.backend.usermanager.users.Waiter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import android.content.ContentValues;
import android.content.Context;
import android.util.Log;

public class UserManager
{    

    public static List<User> users = new ArrayList<>();
    public static int new_id = 0;
    private UserManager() {} //ensures singleton logic

    private static final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;


    public static void loadUsersFromDB(Context context) {
        users.clear();

        DBHandler db = DBHandler.getInstance(context);
        List<User> dbUsers = db.getAllUsers();

        users.addAll(dbUsers);

        for (User u : users)
        {
            if(new_id < u.getId()) {new_id=u.getId();}
        }
        new_id++;

        Log.d("UserManager", "Users loaded from DB: " + users.size() + " with new id: "+new_id);
    }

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

    public static void addUser(Context context, String name, String pass, String email, Role role)
    {
        if(users.isEmpty()) new_id=0;
        DBHandler db = DBHandler.getInstance(context);
        switch (role)
        {
            case ADMIN -> users.add(new Admin(name, pass, email));
            case CHEF -> users.add(new Chef(name, pass, email));
            case WAITER -> users.add(new Waiter(name, pass, email));
        }
        db.insert(DBHandler.USERS, name, pass, email, LocalDateTime.now(), LocalDateTime.now(), role.name());
        //new_id++;
        //db.close();
        Log.d("UserManager", "addUser called, users size: " + users.size());
    }

    public static void modifyUser(Context context, User user, String what, String n)
    {
        DBHandler db = DBHandler.getInstance(context);
        ContentValues cnt = new ContentValues();
        cnt.put(what, n);
        db.getWritableDatabase().update(DBHandler.USERS,
                cnt,
                "id = ?",
                new String[] {String.valueOf(user.getId())});

        cnt = new ContentValues();
        cnt.put(DBHandler.USER_LASTMODIFICATIONDATE, ((LocalDateTime) user.getLastModificationDate()).format(formatter));
        db.getWritableDatabase().update(DBHandler.USERS,
                cnt,
                "id = ?",
                new String[] {String.valueOf(user.getId())});
        //db.close();
    }

    public static void deleteUser(Context context, User u)
    {
        DBHandler db = DBHandler.getInstance(context);
        db.getWritableDatabase().delete(DBHandler.USERS,
                "id = ?",
                new String[] {String.valueOf(u.getId())});
        users.removeIf(user -> user.getId() == u.getId());
        //db.close();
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