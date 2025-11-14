package com.example.singclub;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import java.util.Calendar;
import java.text.SimpleDateFormat;
import java.util.Locale;
import android.net.Uri;
import android.content.Intent;
import android.widget.ImageButton;
import com.example.singclub.data.EventData;
import com.example.singclub.util.ThemeManager;

public class AddEventActivity extends AppCompatActivity {
    private static final String TAG = "AddEventActivity";
    private TextInputEditText titleInput;
    private TextInputEditText descriptionInput;
    private TextInputEditText dateInput;
    private TextInputEditText timeInput;
    private TextInputEditText locationInput;
    private ImageButton locationButton;
    private AutoCompleteTextView typeInput;
    private Calendar calendar;
    private SimpleDateFormat dateFormatter;
    private SimpleDateFormat timeFormatter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate: Initialisation de l'activité");

        try {
            // Initialiser le thème avant de charger le layout
            ThemeManager.initializeTheme(this);
            Log.d(TAG, "Thème initialisé");

            setContentView(R.layout.activity_add_event);
            Log.d(TAG, "Layout chargé avec succès");

            // Configuration de la toolbar
            Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                if (getSupportActionBar() != null) {
                    getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                    getSupportActionBar().setTitle("Ajouter un événement");
                    Log.d(TAG, "Toolbar configurée avec succès");
                }
            } else {
                Log.e(TAG, "Toolbar est null");
            }

            // Initialize formatters
            calendar = Calendar.getInstance();
            dateFormatter = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            timeFormatter = new SimpleDateFormat("HH:mm", Locale.getDefault());

            // Initialize views
            initializeViews();
            setupTypeSpinner();
            setupDateTimePickers();
            setupSaveButton();

            Log.d(TAG, "onCreate: Initialisation terminée avec succès");
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de l'initialisation de AddEventActivity", e);
            Toast.makeText(this, "Erreur lors de l'initialisation", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void initializeViews() {
        titleInput = findViewById(R.id.eventTitleInput);
        descriptionInput = findViewById(R.id.eventDescriptionInput);
        dateInput = findViewById(R.id.eventDateInput);
        timeInput = findViewById(R.id.eventTimeInput);
        locationInput = findViewById(R.id.eventLocationInput);
        locationButton = findViewById(R.id.locationButton);
        typeInput = findViewById(R.id.eventTypeSpinner);

        if (titleInput == null || descriptionInput == null || dateInput == null ||
                timeInput == null || locationInput == null || locationButton == null || typeInput == null) {
            Log.e(TAG, "initializeViews: Une ou plusieurs vues sont null");
            Toast.makeText(this, "Erreur lors de l'initialisation", Toast.LENGTH_LONG).show();
            finish();
        }

        // Configurer le clic sur le bouton de localisation
        locationButton.setOnClickListener(v -> openGoogleMaps());
    }

    private void setupTypeSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.event_types, android.R.layout.simple_dropdown_item_1line);
        typeInput.setAdapter(adapter);
    }

    private void setupDateTimePickers() {
        dateInput.setOnClickListener(v -> showDatePicker());
        timeInput.setOnClickListener(v -> showTimePicker());
    }

    private void setupSaveButton() {
        MaterialButton saveButton = findViewById(R.id.saveButton);
        if (saveButton != null) {
            saveButton.setOnClickListener(v -> saveEvent());
        } else {
            Log.e(TAG, "setupSaveButton: Le bouton de sauvegarde est null");
            Toast.makeText(this, "Erreur lors de l'initialisation", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year1, monthOfYear, dayOfMonth) -> {
                    String selectedDate = String.format(Locale.getDefault(), "%04d-%02d-%02d",
                            year1, monthOfYear + 1, dayOfMonth);
                    dateInput.setText(selectedDate);
                }, year, month, day);
        datePickerDialog.show();
    }

    private void showTimePicker() {
        final Calendar c = Calendar.getInstance();
        int hour = c.get(Calendar.HOUR_OF_DAY);
        int minute = c.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                (view, hourOfDay, minute1) -> {
                    String selectedTime = String.format(Locale.getDefault(), "%02d:%02d",
                            hourOfDay, minute1);
                    timeInput.setText(selectedTime);
                }, hour, minute, true);
        timePickerDialog.show();
    }

    private void saveEvent() {
        try {
            Log.d(TAG, "Début de la sauvegarde de l'événement");
            // Get input values
            String title = titleInput.getText().toString().trim();
            String description = descriptionInput.getText().toString().trim();
            String date = dateInput.getText().toString().trim();
            String time = timeInput.getText().toString().trim();
            String location = locationInput.getText().toString().trim();
            String type = typeInput.getText().toString().trim();

            // Validate input
            if (title.isEmpty() || date.isEmpty() || time.isEmpty() || location.isEmpty() || type.isEmpty()) {
                Log.d(TAG, "Validation échouée: champs requis manquants");
                if (title.isEmpty())
                    titleInput.setError("Ce champ est requis");
                if (date.isEmpty())
                    dateInput.setError("Ce champ est requis");
                if (time.isEmpty())
                    timeInput.setError("Ce champ est requis");
                if (location.isEmpty())
                    locationInput.setError("Ce champ est requis");
                if (type.isEmpty())
                    typeInput.setError("Ce champ est requis");
                return;
            }

            Log.d(TAG, "Événement à sauvegarder: " + title + " - " + date + " " + time + " - " + location);

            // Créer et sauvegarder l'événement
            EventData.Event event = new EventData.Event(title, description, date, time, location, type);
            EventData.getInstance().addEvent(event);

            Toast.makeText(this, "Événement créé avec succès !", Toast.LENGTH_SHORT).show();
            Log.d(TAG, "Événement sauvegardé avec succès");
            finish();

        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de la sauvegarde de l'événement", e);
            Toast.makeText(this, "Erreur lors de la sauvegarde", Toast.LENGTH_LONG).show();
        }
    }

    private void openGoogleMaps() {
        try {
            // Créer l'URI pour Google Maps
            Uri gmmIntentUri = Uri.parse("geo:0,0?q=");
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");

            // Vérifier si Google Maps est installé
            if (mapIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(mapIntent);
            } else {
                // Si Google Maps n'est pas installé, ouvrir le navigateur avec Google Maps
                Intent browserIntent = new Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://www.google.com/maps"));
                startActivity(browserIntent);
            }
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de l'ouverture de Google Maps", e);
            Toast.makeText(this, "Impossible d'ouvrir Google Maps", Toast.LENGTH_SHORT).show();
        }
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