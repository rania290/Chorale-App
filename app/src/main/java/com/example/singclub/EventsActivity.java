package com.example.singclub;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.singclub.adapter.SimpleEventAdapter;
import com.example.singclub.data.EventData;
import com.example.singclub.util.ThemeManager;
import java.util.List;

public class EventsActivity extends AppCompatActivity {
    private static final String TAG = "EventsActivity";
    private RecyclerView recyclerView;
    private LinearLayout emptyView;
    private SimpleEventAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate: Initialisation de l'activité");

        try {
            // Initialiser le thème avant de charger le layout
            ThemeManager.initializeTheme(this);
            Log.d(TAG, "Thème initialisé");

            setContentView(R.layout.activity_events);
            Log.d(TAG, "Layout chargé avec succès");

            // Configuration de la toolbar
            Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                if (getSupportActionBar() != null) {
                    getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                    getSupportActionBar().setTitle("Événements");
                    Log.d(TAG, "Toolbar configurée avec succès");
                }
            } else {
                Log.e(TAG, "Toolbar est null");
            }

            // Configuration du FAB
            setupFab();

            // Configuration du RecyclerView
            setupRecyclerView();

            // Charger les événements
            loadEvents();

            Log.d(TAG, "onCreate: Initialisation terminée avec succès");
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de l'initialisation de EventsActivity", e);
            Toast.makeText(this, "Erreur lors de l'initialisation", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void setupFab() {
        try {
            FloatingActionButton fab = findViewById(R.id.fab_add_event);
            if (fab != null) {
                fab.setOnClickListener(v -> {
                    Log.d(TAG, "Clic sur le FAB d'ajout d'événement");
                    try {
                        Intent intent = new Intent(EventsActivity.this, AddEventActivity.class);
                        startActivity(intent);
                    } catch (Exception e) {
                        Log.e(TAG, "Erreur lors du lancement de AddEventActivity", e);
                        Toast.makeText(EventsActivity.this, "Erreur lors de l'ouverture du formulaire",
                                Toast.LENGTH_SHORT).show();
                    }
                });
                Log.d(TAG, "FAB configuré avec succès");
            } else {
                Log.e(TAG, "FAB est null");
            }
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de la configuration du FAB", e);
        }
    }

    private void setupRecyclerView() {
        try {
            recyclerView = findViewById(R.id.events_recycler_view);
            emptyView = findViewById(R.id.empty_view);

            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(this));
                adapter = new SimpleEventAdapter(EventData.getInstance().getEvents(), this);
                recyclerView.setAdapter(adapter);
                Log.d(TAG, "RecyclerView configuré avec succès");
            } else {
                Log.e(TAG, "RecyclerView est null");
            }
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de la configuration du RecyclerView", e);
        }
    }

    private void loadEvents() {
        try {
            List<EventData.Event> events = EventData.getInstance().getEvents();
            Log.d(TAG, "Chargement de " + events.size() + " événements");

            if (events.isEmpty()) {
                // Afficher la vue vide
                if (recyclerView != null)
                    recyclerView.setVisibility(View.GONE);
                if (emptyView != null)
                    emptyView.setVisibility(View.VISIBLE);
            } else {
                // Afficher la liste des événements
                if (recyclerView != null)
                    recyclerView.setVisibility(View.VISIBLE);
                if (emptyView != null)
                    emptyView.setVisibility(View.GONE);
                if (adapter != null)
                    adapter.updateEvents(events);
            }
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors du chargement des événements", e);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Recharger les événements quand on revient sur cette activité
        loadEvents();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}