package com.example.myapplication_test.backend.usermanager.users;
import com.example.myapplication_test.backend.usermanager.*;

import java.time.LocalDateTime;


public class Waiter extends User
{
    public Waiter(String name, String pass, String email)
    {
        super(name, pass, email, Role.WAITER);
    }
    public Waiter (int id, String name, String pass, String email, LocalDateTime creationDate, LocalDateTime lastModificationDate)
    {
        super(id, name, pass, email, Role.WAITER, creationDate, lastModificationDate);
    }
}
