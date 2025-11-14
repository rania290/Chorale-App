package com.example.singclub.viewmodel;

import android.app.Application;
import android.util.Log;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.singclub.data.dao.EventDao;
import com.example.singclub.data.database.AppDatabase;
import com.example.singclub.data.entity.EventEntity;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EventViewModel extends AndroidViewModel {
    private static final String TAG = "EventViewModel";
    private final EventDao eventDao;
    private final LiveData<List<EventEntity>> allEvents;
    private final ExecutorService executorService;

    public EventViewModel(Application application) {
        super(application);
        Log.d(TAG, "Initialisation du ViewModel");
        try {
            AppDatabase db = AppDatabase.getDatabase(application);
            eventDao = db.eventDao();
            allEvents = eventDao.getAllEvents();
            executorService = Executors.newSingleThreadExecutor();
            Log.d(TAG, "Base de données et DAO initialisés avec succès");
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de l'initialisation de la base de données", e);
            throw new RuntimeException("Erreur d'initialisation de la base de données", e);
        }
    }

    public LiveData<List<EventEntity>> getAllEvents() {
        Log.d(TAG, "getAllEvents appelé");
        return allEvents;
    }

    public LiveData<EventEntity> getEventById(long id) {
        Log.d(TAG, "getEventById appelé avec id: " + id);
        return eventDao.getEventById(id);
    }

    public void insert(EventEntity event) {
        Log.d(TAG, "Insertion d'un nouvel événement: " + event.getTitle());
        AppDatabase.databaseWriteExecutor.execute(() -> {
            try {
                eventDao.insert(event);
                Log.d(TAG, "Événement inséré avec succès");
            } catch (Exception e) {
                Log.e(TAG, "Erreur lors de l'insertion de l'événement", e);
            }
        });
    }

    public void update(EventEntity event) {
        Log.d(TAG, "Mise à jour de l'événement: " + event.getTitle());
        AppDatabase.databaseWriteExecutor.execute(() -> {
            try {
                eventDao.update(event);
                Log.d(TAG, "Événement mis à jour avec succès");
            } catch (Exception e) {
                Log.e(TAG, "Erreur lors de la mise à jour de l'événement", e);
            }
        });
    }

    public void delete(EventEntity event) {
        Log.d(TAG, "Suppression de l'événement: " + event.getTitle());
        AppDatabase.databaseWriteExecutor.execute(() -> {
            try {
                eventDao.delete(event);
                Log.d(TAG, "Événement supprimé avec succès");
            } catch (Exception e) {
                Log.e(TAG, "Erreur lors de la suppression de l'événement", e);
            }
        });
    }

    public LiveData<List<EventEntity>> getEventsByType(String type) {
        Log.d(TAG, "getEventsByType appelé avec type: " + type);
        return eventDao.getEventsByType(type);
    }

    public LiveData<List<EventEntity>> getEventsByDate(String date) {
        Log.d(TAG, "getEventsByDate appelé avec date: " + date);
        return eventDao.getEventsByDate(date);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        executorService.shutdown();
    }
}