package com.example.singclub.data.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.singclub.data.dao.MemberDao;
import com.example.singclub.data.dao.EventDao;
import com.example.singclub.data.dao.PaymentDao;
import com.example.singclub.data.entity.MemberEntity;
import com.example.singclub.data.entity.EventEntity;
import com.example.singclub.data.entity.PaymentEntity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = { MemberEntity.class, EventEntity.class, PaymentEntity.class }, version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static final String DATABASE_NAME = "singclub_db";
    private static volatile AppDatabase INSTANCE;

    // Executor for database operations
    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(4);

    public static void destroyInstance() {
    }

    public abstract MemberDao memberDao();

    public abstract EventDao eventDao();

    public abstract PaymentDao paymentDao();

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            DATABASE_NAME)
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}