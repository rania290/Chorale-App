package com.example.singclub.data;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class EventStorage {
    private static final String TAG = "EventStorage";
    private static final String PREFS_NAME = "singclub_events";
    private static final String EVENTS_KEY = "events_list";

    private SharedPreferences sharedPreferences;
    private Gson gson;

    public EventStorage(Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        this.gson = new Gson();
    }

    public void saveEvents(List<EventData.Event> events) {
        try {
            String eventsJson = gson.toJson(events);
            sharedPreferences.edit()
                    .putString(EVENTS_KEY, eventsJson)
                    .apply();
            Log.d(TAG, "Événements sauvegardés: " + events.size() + " événements");
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de la sauvegarde des événements", e);
        }
    }

    public List<EventData.Event> loadEvents() {
        try {
            String eventsJson = sharedPreferences.getString(EVENTS_KEY, null);
            if (eventsJson != null && !eventsJson.isEmpty()) {
                Type listType = new TypeToken<List<EventData.Event>>() {
                }.getType();
                List<EventData.Event> events = gson.fromJson(eventsJson, listType);
                Log.d(TAG, "Événements chargés: " + events.size() + " événements");
                return events;
            }
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors du chargement des événements", e);
        }
        Log.d(TAG, "Aucun événement trouvé, retour d'une liste vide");
        return new ArrayList<>();
    }

    public void clearEvents() {
        try {
            sharedPreferences.edit()
                    .remove(EVENTS_KEY)
                    .apply();
            Log.d(TAG, "Tous les événements ont été supprimés");
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de la suppression des événements", e);
        }
    }
}

