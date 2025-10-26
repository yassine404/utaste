package com.example.myapplication_test.backend.usermanager;

import android.content.Context;

import java.time.LocalDate;
import java.time.LocalDateTime;

public abstract class User implements UserInterface
{
    private String name;
    private String pass;
    private String email;
    private final LocalDateTime creationDate;
    private LocalDateTime lastModificationDate;
    private final Role role;
    private final int id;

//creating constructor
    public User(String name, String pass, String email, Role role)
    {
        this.name = name;
        this.pass = pass;
        this.email = email;
        this.role = role;
        this.creationDate = LocalDateTime.now();
        this.lastModificationDate = LocalDateTime.now();
        id = ++UserManager.new_id; // Will always increment, independent of if users are removed
    }
//loading from db constructor
    public User(int id, String name, String pass, String email, Role role, LocalDateTime creationDate, LocalDateTime lastModificationDate)
    {
        this.name = name;
        this.pass = pass;
        this.email = email;
        this.role = role;
        this.creationDate = creationDate;
        this.lastModificationDate = lastModificationDate;
        this.id = id;
    }

    //get
    @Override
    public String getName() {return this.name;};
    @Override
    public String getEmail() {return this.email;};
    @Override
    public LocalDateTime getCreationDate() {return this.creationDate;};
    @Override
    public LocalDateTime getLastModificationDate() {return this.lastModificationDate;};
    @Override
    public Role getRole() {return this.role;};
    @Override
    public int getId() {return this.id;}
    public String getPass() {return this.pass;}

    //set

    public void changeName(Context context, String n)
    {
        this.name = n;
        this.lastModificationDate = LocalDateTime.now();
        UserManager.modifyUser(context, this, "name", n);
    }
    public void changePass(Context context, String n)
    {
        this.pass = n;
        this.lastModificationDate = LocalDateTime.now();
        UserManager.modifyUser(context, this, "pass", n);
    }

    public void changeEmail(Context context, String n)
    {
        this.email = n;
        this.lastModificationDate = LocalDateTime.now();
        UserManager.modifyUser(context, this, "email", n);
    }
    

    //methods
    protected boolean passMatch(String pass) {return (this.pass).equals(pass);};


}