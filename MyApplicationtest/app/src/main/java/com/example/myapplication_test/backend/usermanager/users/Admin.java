package com.example.myapplication_test.backend.usermanager.users;
import com.example.myapplication_test.backend.usermanager.*;

import java.time.LocalDateTime;


public class Admin extends User
{
    public Admin(String name, String pass, String email)
    {
        super(name, pass, email, Role.ADMIN);
    }
    public Admin (int id, String name, String pass, String email, LocalDateTime creationDate, LocalDateTime lastModificationDate)
    {
        super(id, name, pass, email, Role.ADMIN, creationDate, lastModificationDate);
    }
}
