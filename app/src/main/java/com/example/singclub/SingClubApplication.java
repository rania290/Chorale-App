package com.example.singclub;

import android.app.Application;
import com.example.singclub.util.ThemeManager;

public class SingClubApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        // Initialiser le thème au démarrage de l'application
        ThemeManager.initializeTheme(this);
    }
}

