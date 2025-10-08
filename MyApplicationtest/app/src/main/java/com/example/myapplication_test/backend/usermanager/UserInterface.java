package com.example.myapplication_test.backend.usermanager;

import java.time.LocalDateTime;

public interface UserInterface
{
    public String getName();
    public String getEmail();
    public LocalDateTime getCreationDate();
    public LocalDateTime getLastModificationDate();
    public Role getRole();
    public int getId();

}