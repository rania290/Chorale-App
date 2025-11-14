package com.example.singclub;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.example.singclub.data.EventData;
import com.example.singclub.util.ThemeManager;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";
    private MaterialButton viewMembersButton;
    private MaterialButton viewEventsButton;
    private MaterialButton settingsButton;
    private MaterialButton viewFinancesButton;
    private MaterialCardView membersCard, eventsCard, settingsCard;
    private MaterialCardView financesCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate: Démarrage de MainActivity");

        // Demande de permission pour les notifications sur Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(
                    android.Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(
                        new String[] { android.Manifest.permission.POST_NOTIFICATIONS },
                        1);
            }
        }

        try {
            // Initialiser le thème avant de charger le layout
            ThemeManager.initializeTheme(this);
            Log.d(TAG, "Thème initialisé");

            setContentView(R.layout.activity_main);
            Log.d(TAG, "Layout chargé avec succès");

            // Initialisation du stockage local des événements
            EventData.getInstance().initialize(this);
            Log.d(TAG, "Stockage local des événements initialisé");

            // Configuration de la toolbar
            Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                if (getSupportActionBar() != null) {
                    getSupportActionBar().setTitle("SingClub");
                    Log.d(TAG, "Toolbar configurée avec succès");
                }
            } else {
                Log.e(TAG, "Toolbar est null");
            }

            // Initialisation des vues
            initializeViews();
            setupClickListeners();

            Log.d(TAG, "Initialisation de MainActivity terminée avec succès");
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de l'initialisation de MainActivity", e);
            Toast.makeText(this, "Erreur lors du démarrage de l'application", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void initializeViews() {
        Log.d(TAG, "Initialisation des vues");
        try {
            // Initialisation des boutons
            viewMembersButton = findViewById(R.id.viewMembersButton);
            viewEventsButton = findViewById(R.id.viewEventsButton);
            settingsButton = findViewById(R.id.settingsButton);
            viewFinancesButton = findViewById(R.id.viewFinancesButton);

            // Initialisation des cartes
            membersCard = findViewById(R.id.membersCard);
            eventsCard = findViewById(R.id.eventsCard);
            settingsCard = findViewById(R.id.settingsCard);
            financesCard = findViewById(R.id.financesCard);

            // Vérification des vues
            if (viewMembersButton == null)
                Log.e(TAG, "viewMembersButton est null");
            if (viewEventsButton == null)
                Log.e(TAG, "viewEventsButton est null");
            if (settingsButton == null)
                Log.e(TAG, "settingsButton est null");
            if (viewFinancesButton == null)
                Log.e(TAG, "viewFinancesButton est null");
            if (membersCard == null)
                Log.e(TAG, "membersCard est null");
            if (eventsCard == null)
                Log.e(TAG, "eventsCard est null");
            if (settingsCard == null)
                Log.e(TAG, "settingsCard est null");
            if (financesCard == null)
                Log.e(TAG, "financesCard est null");

            Log.d(TAG, "Vues initialisées avec succès");
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de l'initialisation des vues", e);
            throw e;
        }
    }

    private void setupClickListeners() {
        Log.d(TAG, "Configuration des listeners");
        try {
            // Configuration des clics sur les boutons
            if (viewMembersButton != null) {
                viewMembersButton.setOnClickListener(v -> {
                    Log.d(TAG, "Clic sur le bouton Voir les membres");
                    try {
                        Intent intent = new Intent(MainActivity.this, MemberListActivity.class);
                        startActivity(intent);
                    } catch (Exception e) {
                        Log.e(TAG, "Erreur lors du lancement de MemberListActivity", e);
                        Toast.makeText(this, "Erreur lors de l'ouverture de la liste des membres", Toast.LENGTH_SHORT)
                                .show();
                    }
                });
            }
            if (viewFinancesButton != null) {
                viewFinancesButton.setOnClickListener(v -> {
                    Log.d(TAG, "Clic sur le bouton Voir les finances");
                    try {
                        Intent intent = new Intent(MainActivity.this, FinanceActivity.class);
                        startActivity(intent);
                    } catch (Exception e) {
                        Log.e(TAG, "Erreur lors du lancement de FinanceActivity", e);
                        Toast.makeText(this, "Erreur lors de l'ouverture des finances", Toast.LENGTH_SHORT)
                                .show();
                    }
                });
            }

            // Configuration des clics sur les cartes
            if (membersCard != null) {
                membersCard.setOnClickListener(v -> {
                    Log.d(TAG, "Clic sur la carte Membres");
                    try {
                        Intent intent = new Intent(MainActivity.this, MemberListActivity.class);
                        startActivity(intent);
                    } catch (Exception e) {
                        Log.e(TAG, "Erreur lors du lancement de MemberListActivity", e);
                        Toast.makeText(this, "Erreur lors de l'ouverture de la liste des membres", Toast.LENGTH_SHORT)
                                .show();
                    }
                });
            }
            if (eventsCard != null) {
                eventsCard.setOnClickListener(v -> {
                    Log.d(TAG, "Clic sur la carte Événements");
                    try {
                        Intent intent = new Intent(MainActivity.this, EventsActivity.class);
                        startActivity(intent);
                    } catch (Exception e) {
                        Log.e(TAG, "Erreur lors du lancement de EventsActivity", e);
                        Toast.makeText(this, "Erreur lors de l'ouverture des événements", Toast.LENGTH_SHORT)
                                .show();
                    }
                });
            }
            if (financesCard != null) {
                financesCard.setOnClickListener(v -> {
                    Log.d(TAG, "Clic sur la carte Finances");
                    try {
                        Intent intent = new Intent(MainActivity.this, FinanceActivity.class);
                        startActivity(intent);
                    } catch (Exception e) {
                        Log.e(TAG, "Erreur lors du lancement de FinanceActivity", e);
                        Toast.makeText(this, "Erreur lors de l'ouverture des finances", Toast.LENGTH_SHORT)
                                .show();
                    }
                });
            }
            if (settingsCard != null) {
                settingsCard.setOnClickListener(v -> {
                    Log.d(TAG, "Clic sur la carte Paramètres");
                    try {
                        Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
                        startActivity(intent);
                    } catch (Exception e) {
                        Log.e(TAG, "Erreur lors du lancement de SettingsActivity", e);
                        Toast.makeText(this, "Erreur lors de l'ouverture des paramètres", Toast.LENGTH_SHORT)
                                .show();
                    }
                });
            }

            if (viewEventsButton != null) {
                viewEventsButton.setOnClickListener(v -> {
                    Log.d(TAG, "Clic sur le bouton Voir les événements");
                    try {
                        Intent intent = new Intent(MainActivity.this, EventsActivity.class);
                        startActivity(intent);
                    } catch (Exception e) {
                        Log.e(TAG, "Erreur lors du lancement de EventsActivity", e);
                        Toast.makeText(this, "Erreur lors de l'ouverture des événements", Toast.LENGTH_SHORT).show();
                    }
                });
            }

            if (settingsButton != null) {
                settingsButton.setOnClickListener(v -> {
                    Log.d(TAG, "Clic sur le bouton Paramètres");
                    try {
                        Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
                        startActivity(intent);
                    } catch (Exception e) {
                        Log.e(TAG, "Erreur lors du lancement de SettingsActivity", e);
                        Toast.makeText(this, "Erreur lors de l'ouverture des paramètres", Toast.LENGTH_SHORT).show();
                    }
                });
            }

            Log.d(TAG, "Listeners configurés avec succès");
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de la configuration des listeners", e);
            throw e;
        }
    }
}