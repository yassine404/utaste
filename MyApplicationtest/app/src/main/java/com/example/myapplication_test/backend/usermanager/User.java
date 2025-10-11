package com.example.myapplication_test.backend.usermanager;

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

    public User(String name, String pass, String email, Role role)
    {
        this.name = name;
        this.pass = pass;
        this.email = email;
        this.role = role;
        this.creationDate = LocalDateTime.now();
        this.lastModificationDate = LocalDateTime.now();
        id = UserManager.new_id++; // Will always increment, independent of if users are removed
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

    //set
    private void modify(Runnable run)
    {
        this.lastModificationDate = LocalDateTime.now();
        run.run();
    }

    public void changeName(String n) {modify(() -> this.name = n);}
    public void changePass(String n) {modify(() -> this.pass = n);}
    public void changeEmail(String n) {modify(() -> this.email = n);}
    

    //methods
    protected boolean passMatch(String pass) {return (this.pass).equals(pass);};


}