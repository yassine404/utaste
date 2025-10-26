package com.example.myapplication_test.backend.usermanager.users;
import com.example.myapplication_test.backend.usermanager.*;

import java.time.LocalDateTime;


public class Chef extends User
{
    public Chef(String name, String pass, String email)
    {
        super(name, pass, email, Role.CHEF);
    }
    public Chef (int id, String name, String pass, String email, LocalDateTime creationDate, LocalDateTime lastModificationDate)
    {
        super(id, name, pass, email, Role.CHEF, creationDate, lastModificationDate);
    }
}
