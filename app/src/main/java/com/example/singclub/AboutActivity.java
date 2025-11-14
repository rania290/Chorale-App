package com.example.singclub;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.card.MaterialCardView;

public class AboutActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // Configuration de la toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("À propos");
        }

        // Initialisation des vues
        TextView versionText = findViewById(R.id.versionText);
        TextView descriptionText = findViewById(R.id.descriptionText);
        TextView developerText = findViewById(R.id.developerText);
        TextView contactText = findViewById(R.id.contactText);

        // Définition des textes
        versionText.setText("Version 1.0.0");
        descriptionText.setText(
                "SingClub est une application de gestion pour les clubs de chant. Elle permet de gérer les membres, les événements et les chansons du club.");
        developerText.setText("Développé par votre équipe");
        contactText.setText("Pour toute question ou suggestion, contactez-nous à :\nsupport@singclub.com");
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}