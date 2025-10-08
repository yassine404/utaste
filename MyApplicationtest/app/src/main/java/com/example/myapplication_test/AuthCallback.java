package com.example.myapplication_test;

import com.example.myapplication_test.backend.usermanager.*;

public interface AuthCallback {
    default void onSuccess(User user) // User est ton modèle utilisateur
    {

    }

    default void onError(Throwable t) // Pour gérer les erreurs réseau ou d’authentificat
    {

    }
}
