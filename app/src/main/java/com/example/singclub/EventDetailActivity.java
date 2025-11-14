package com.example.singclub;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.button.MaterialButton;
import com.example.singclub.data.EventData;
import com.example.singclub.util.ThemeManager;

public class EventDetailActivity extends AppCompatActivity {
    private static final String TAG = "EventDetailActivity";
    private EventData.Event event;
    private int eventIndex;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate: Initialisation de l'activité");

        try {
            // Initialiser le thème avant de charger le layout
            ThemeManager.initializeTheme(this);
            Log.d(TAG, "Thème initialisé");

            setContentView(R.layout.activity_event_detail);
            Log.d(TAG, "Layout chargé avec succès");

            // Récupérer l'index de l'événement depuis l'intent
            eventIndex = getIntent().getIntExtra("event_index", -1);
            if (eventIndex == -1) {
                Log.e(TAG, "Index d'événement invalide");
                Toast.makeText(this, "Erreur: événement introuvable", Toast.LENGTH_LONG).show();
                finish();
                return;
            }

            // Récupérer l'événement
            event = EventData.getInstance().getEvents().get(eventIndex);
            if (event == null) {
                Log.e(TAG, "Événement introuvable");
                Toast.makeText(this, "Erreur: événement introuvable", Toast.LENGTH_LONG).show();
                finish();
                return;
            }

            // Configuration de la toolbar
            setupToolbar();

            // Initialisation des vues
            initializeViews();

            // Configuration des boutons
            setupButtons();

            Log.d(TAG, "onCreate: Initialisation terminée avec succès");
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de l'initialisation de EventDetailActivity", e);
            Toast.makeText(this, "Erreur lors de l'initialisation", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("Détails de l'événement");
                Log.d(TAG, "Toolbar configurée avec succès");
            }
        } else {
            Log.e(TAG, "Toolbar est null");
        }
    }

    private void initializeViews() {
        TextView titleText = findViewById(R.id.event_title);
        TextView typeText = findViewById(R.id.event_type);
        TextView dateTimeText = findViewById(R.id.event_date_time);
        TextView locationText = findViewById(R.id.event_location);
        TextView descriptionText = findViewById(R.id.event_description);

        if (titleText != null)
            titleText.setText(event.getTitle());
        if (typeText != null)
            typeText.setText(event.getType());
        if (dateTimeText != null)
            dateTimeText.setText(event.getDate() + " à " + event.getTime());
        if (locationText != null)
            locationText.setText(event.getLocation());
        if (descriptionText != null) {
            String description = event.getDescription();
            if (description == null || description.trim().isEmpty()) {
                descriptionText.setText("Aucune description");
                descriptionText.setTextColor(0xFF999999);
            } else {
                descriptionText.setText(description);
            }
        }
    }

    private void setupButtons() {
        // Bouton Partager
        MaterialButton shareButton = findViewById(R.id.btn_share);
        if (shareButton != null) {
            shareButton.setOnClickListener(v -> shareEvent());
        }

        // Bouton Navigation
        MaterialButton navigationButton = findViewById(R.id.btn_navigation);
        if (navigationButton != null) {
            navigationButton.setOnClickListener(v -> openNavigation());
        }

        // Bouton Supprimer
        MaterialButton deleteButton = findViewById(R.id.btn_delete);
        if (deleteButton != null) {
            deleteButton.setOnClickListener(v -> showDeleteConfirmation());
        }
    }

    private void shareEvent() {
        try {
            String shareText = "🎵 " + event.getTitle() + "\n\n" +
                    "📅 " + event.getDate() + " à " + event.getTime() + "\n" +
                    "📍 " + event.getLocation() + "\n" +
                    "🏷️ " + event.getType() + "\n\n";

            if (event.getDescription() != null && !event.getDescription().trim().isEmpty()) {
                shareText += "📝 " + event.getDescription() + "\n\n";
            }

            shareText += "Partagé depuis SingClub 🎤";

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Événement SingClub: " + event.getTitle());

            startActivity(Intent.createChooser(shareIntent, "Partager l'événement"));
            Log.d(TAG, "Partage de l'événement lancé");
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors du partage", e);
            Toast.makeText(this, "Erreur lors du partage", Toast.LENGTH_SHORT).show();
        }
    }

    private void openNavigation() {
        try {
            String location = event.getLocation();
            if (location == null || location.trim().isEmpty()) {
                Toast.makeText(this, "Lieu non spécifié", Toast.LENGTH_SHORT).show();
                return;
            }

            // Créer l'URI pour Google Maps
            Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");

            // Vérifier si Google Maps est installé
            if (mapIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(mapIntent);
                Log.d(TAG, "Navigation vers: " + location);
            } else {
                // Si Google Maps n'est pas installé, ouvrir le navigateur
                Intent browserIntent = new Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://www.google.com/maps/search/?api=1&query=" + Uri.encode(location)));
                startActivity(browserIntent);
                Log.d(TAG, "Navigation via navigateur vers: " + location);
            }
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de l'ouverture de la navigation", e);
            Toast.makeText(this, "Erreur lors de l'ouverture de la carte", Toast.LENGTH_SHORT).show();
        }
    }

    private void showDeleteConfirmation() {
        new AlertDialog.Builder(this)
                .setTitle("Supprimer l'événement")
                .setMessage("Êtes-vous sûr de vouloir supprimer cet événement ? Cette action est irréversible.")
                .setPositiveButton("Supprimer", (dialog, which) -> deleteEvent())
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void deleteEvent() {
        try {
            EventData.getInstance().removeEvent(eventIndex);
            Toast.makeText(this, "Événement supprimé avec succès", Toast.LENGTH_SHORT).show();
            Log.d(TAG, "Événement supprimé: " + event.getTitle());
            finish();
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de la suppression", e);
            Toast.makeText(this, "Erreur lors de la suppression", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}