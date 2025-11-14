package com.example.singclub.util;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.preference.PreferenceManager;
import com.example.singclub.EventDetailActivity;
import com.example.singclub.R;
import com.example.singclub.data.entity.EventEntity;
import com.example.singclub.EventsActivity;

public class NotificationHelper {
    private static final String TAG = "NotificationHelper";
    private static final String CHANNEL_ID = "event_notifications";
    private static final int NOTIFICATION_ID = 1;
    private static final String PREF_NOTIFICATIONS_ENABLED = "notifications_enabled";

    public static void enableNotifications(Context context) {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
        prefs.edit().putBoolean(PREF_NOTIFICATIONS_ENABLED, true).apply();
        createNotificationChannel(context);
        Log.d(TAG, "Notifications activées");
    }

    public static void disableNotifications(Context context) {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
        prefs.edit().putBoolean(PREF_NOTIFICATIONS_ENABLED, false).apply();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationManager notificationManager = context.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.deleteNotificationChannel(CHANNEL_ID);
            }
        }
        Log.d(TAG, "Notifications désactivées");
    }

    public static boolean areNotificationsEnabled(Context context) {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
        boolean enabled = prefs.getBoolean(PREF_NOTIFICATIONS_ENABLED, true);
        boolean systemEnabled = NotificationManagerCompat.from(context).areNotificationsEnabled();
        return enabled && systemEnabled;
    }

    public static void openNotificationSettings(Context context) {
        Intent intent;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            intent = new Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                    .putExtra(Settings.EXTRA_APP_PACKAGE, context.getPackageName());
        } else {
            intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
                    .setData(android.net.Uri.parse("package:" + context.getPackageName()));
        }
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(intent);
    }

    public static void createNotificationChannel(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                NotificationManager notificationManager = context.getSystemService(NotificationManager.class);
                if (notificationManager == null) {
                    Log.e(TAG, "NotificationManager est null");
                    return;
                }

                // Vérifier si le canal existe déjà
                if (notificationManager.getNotificationChannel(CHANNEL_ID) != null) {
                    Log.d(TAG, "Canal de notification existe déjà");
                    return;
                }

                // Configurer le son
                Uri soundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
                AudioAttributes audioAttributes = new AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .setUsage(AudioAttributes.USAGE_NOTIFICATION_EVENT)
                        .build();

                // Créer le canal avec une importance élevée
                NotificationChannel channel = new NotificationChannel(
                        CHANNEL_ID,
                        "Notifications d'événements",
                        NotificationManager.IMPORTANCE_HIGH);

                channel.setDescription("Notifications pour les nouveaux événements");
                channel.enableLights(true);
                channel.enableVibration(true);
                channel.setVibrationPattern(new long[] { 0, 500, 200, 500 });
                channel.setSound(soundUri, audioAttributes);
                channel.setLockscreenVisibility(NotificationCompat.VISIBILITY_PUBLIC);

                notificationManager.createNotificationChannel(channel);
                Log.d(TAG, "Canal de notification créé avec succès");
            }
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de la création du canal de notification", e);
        }
    }

    public static void showEventAddedNotification(Context context, EventEntity event) {
        Intent intent = new Intent(context, EventsActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

        PendingIntent pendingIntent = PendingIntent.getActivity(
                context,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_calendar)
                .setContentTitle(context.getString(R.string.notification_event_added_title))
                .setContentText(String.format(
                        context.getString(R.string.notification_event_added_text),
                        event.getTitle()))
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setSound(RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION))
                .setAutoCancel(true)
                .setContentIntent(pendingIntent);

        NotificationManager notificationManager = (NotificationManager) context
                .getSystemService(Context.NOTIFICATION_SERVICE);

        if (notificationManager != null) {
            notificationManager.notify(NOTIFICATION_ID, builder.build());
        }
    }

    public static void sendEventNotification(Context context, EventEntity event) {
        if (!areNotificationsEnabled(context)) {
            Log.d(TAG, "Les notifications sont désactivées, notification non envoyée");
            return;
        }

        try {
            NotificationManager notificationManager = (NotificationManager) context
                    .getSystemService(Context.NOTIFICATION_SERVICE);
            if (notificationManager == null) {
                Log.e(TAG, "NotificationManager est null");
                return;
            }

            // Créer l'intent pour ouvrir l'événement
            Intent intent = new Intent(context, EventDetailActivity.class);
            intent.putExtra("event_id", event.getId());
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);

            PendingIntent pendingIntent = PendingIntent.getActivity(
                    context,
                    0,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

            // Configurer le son
            Uri soundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);

            // Construire le texte détaillé de la notification
            String bigText = String.format("%s\n\nDate: %s\nHeure: %s\nLieu: %s\nType: %s",
                    event.getDescription(),
                    event.getDate(),
                    event.getTime(),
                    event.getLocation(),
                    event.getType());

            // Construire la notification
            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                    .setSmallIcon(R.drawable.ic_calendar)
                    .setContentTitle(event.getTitle())
                    .setContentText(String.format("Nouvel événement le %s à %s", event.getDate(), event.getTime()))
                    .setStyle(new NotificationCompat.BigTextStyle()
                            .bigText(bigText))
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setCategory(NotificationCompat.CATEGORY_EVENT)
                    .setAutoCancel(true)
                    .setSound(soundUri)
                    .setDefaults(NotificationCompat.DEFAULT_ALL)
                    .setVibrate(new long[] { 0, 500, 200, 500 })
                    .setContentIntent(pendingIntent);

            // Envoyer la notification
            notificationManager.notify((int) System.currentTimeMillis(), builder.build());
            Log.d(TAG, "Notification envoyée avec succès pour l'événement: " + event.getTitle());

        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de l'envoi de la notification", e);
        }
    }
}