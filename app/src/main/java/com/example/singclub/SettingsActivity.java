package com.example.singclub;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.SwitchPreferenceCompat;
import com.example.singclub.util.NotificationHelper;
import com.example.singclub.util.ThemeManager;
import java.util.Locale;

public class SettingsActivity extends AppCompatActivity {
    private static final String TAG = "SettingsActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // Configuration de la toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.settings);
        }

        // Charger le fragment de préférences
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.settings_container, new SettingsFragment())
                .commit();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public static class SettingsFragment extends PreferenceFragmentCompat {
        @Override
        public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
            setPreferencesFromResource(R.xml.preferences, rootKey);

            // Gérer les notifications
            SwitchPreferenceCompat notificationsSwitch = findPreference("notifications_enabled");
            if (notificationsSwitch != null) {
                notificationsSwitch.setOnPreferenceChangeListener((preference, newValue) -> {
                    boolean enabled = (Boolean) newValue;
                    if (enabled) {
                        NotificationHelper.enableNotifications(requireContext());
                        Toast.makeText(requireContext(), R.string.notifications_enabled, Toast.LENGTH_SHORT).show();
                    } else {
                        NotificationHelper.disableNotifications(requireContext());
                        Toast.makeText(requireContext(), R.string.notifications_disabled, Toast.LENGTH_SHORT).show();
                    }
                    return true;
                });
            }

            // Gérer le mode sombre
            SwitchPreferenceCompat darkModeSwitch = findPreference("dark_mode");
            if (darkModeSwitch != null) {
                // Initialiser l'état du switch avec la valeur sauvegardée
                darkModeSwitch.setChecked(ThemeManager.isDarkMode(requireContext()));

                darkModeSwitch.setOnPreferenceChangeListener((preference, newValue) -> {
                    boolean enabled = (Boolean) newValue;
                    ThemeManager.saveThemePreference(requireContext(), enabled);
                    ThemeManager.setTheme(enabled);

                    // Redémarrer l'activité pour appliquer le thème
                    requireActivity().recreate();
                    return true;
                });
            }

            // Gérer la langue
            Preference languagePreference = findPreference("language");
            if (languagePreference != null) {
                languagePreference.setOnPreferenceChangeListener((preference, newValue) -> {
                    String language = (String) newValue;
                    updateLanguage(language);
                    return true;
                });
            }

            // Gérer la synchronisation du calendrier
            SwitchPreferenceCompat syncCalendarSwitch = findPreference("sync_calendar");
            if (syncCalendarSwitch != null) {
                syncCalendarSwitch.setOnPreferenceChangeListener((preference, newValue) -> {
                    boolean enabled = (Boolean) newValue;
                    Toast.makeText(requireContext(),
                            enabled ? "Synchronisation avec le calendrier activée"
                                    : "Synchronisation avec le calendrier désactivée",
                            Toast.LENGTH_SHORT).show();
                    return true;
                });
            }

            // Gérer la sauvegarde des données
            Preference backupPreference = findPreference("backup_data");
            if (backupPreference != null) {
                backupPreference.setOnPreferenceClickListener(preference -> {
                    // TODO: Implémenter la sauvegarde des données
                    Toast.makeText(requireContext(), "Fonctionnalité de sauvegarde à venir", Toast.LENGTH_SHORT).show();
                    return true;
                });
            }

            // Gérer la restauration des données
            Preference restorePreference = findPreference("restore_data");
            if (restorePreference != null) {
                restorePreference.setOnPreferenceClickListener(preference -> {
                    // TODO: Implémenter la restauration des données
                    Toast.makeText(requireContext(), "Fonctionnalité de restauration à venir", Toast.LENGTH_SHORT)
                            .show();
                    return true;
                });
            }

            // Gérer l'écran À propos
            Preference aboutPreference = findPreference("about");
            if (aboutPreference != null) {
                aboutPreference.setOnPreferenceClickListener(preference -> {
                    startActivity(new Intent(requireContext(), AboutActivity.class));
                    return true;
                });
            }

            // Afficher la version
            Preference versionPreference = findPreference("version");
            if (versionPreference != null) {
                try {
                    String versionName = requireContext().getPackageManager()
                            .getPackageInfo(requireContext().getPackageName(), 0).versionName;
                    versionPreference.setSummary(versionName);
                } catch (Exception e) {
                    versionPreference.setSummary("1.0.0");
                }
            }
        }

        private void updateLanguage(String languageCode) {
            Locale locale = new Locale(languageCode);
            Locale.setDefault(locale);
            android.content.res.Configuration config = new android.content.res.Configuration();
            config.locale = locale;
            requireContext().getResources().updateConfiguration(config,
                    requireContext().getResources().getDisplayMetrics());

            // Redémarrer l'activité pour appliquer les changements
            Intent intent = new Intent(requireContext(), MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        }
    }
}