package com.example.singclub.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.singclub.data.entity.EventEntity;

import java.util.List;

@Dao
public interface EventDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(EventEntity event);

    @Update
    void update(EventEntity event);

    @Delete
    void delete(EventEntity event);

    @Query("SELECT * FROM events ORDER BY date ASC, time ASC")
    LiveData<List<EventEntity>> getAllEvents();

    @Query("SELECT * FROM events WHERE id = :id")
    LiveData<EventEntity> getEventById(long id);

    @Query("DELETE FROM events WHERE id = :id")
    void deleteById(long id);

    @Query("SELECT * FROM events WHERE date >= :currentDate ORDER BY date ASC, time ASC LIMIT 1")
    LiveData<EventEntity> getNextEvent(String currentDate);

    @Query("SELECT * FROM events WHERE type = :type")
    LiveData<List<EventEntity>> getEventsByType(String type);

    @Query("SELECT * FROM events WHERE date = :date")
    LiveData<List<EventEntity>> getEventsByDate(String date);
}