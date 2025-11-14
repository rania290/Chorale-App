package com.example.singclub;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.example.singclub.data.entity.MemberEntity;
import com.example.singclub.viewmodel.MemberViewModel;

public class AddMemberActivity extends AppCompatActivity {
    private static final String TAG = "AddMemberActivity";
    private TextInputEditText nameInput;
    private TextInputEditText emailInput;
    private TextInputEditText phoneInput;
    private TextInputLayout nameLayout;
    private TextInputLayout emailLayout;
    private TextInputLayout phoneLayout;
    private MemberViewModel memberViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_member);

        // Configuration de la toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.add_member);
        }

        // Initialize ViewModel
        try {
            memberViewModel = new ViewModelProvider(this).get(MemberViewModel.class);
            Log.d(TAG, "ViewModel initialisé avec succès");
        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de l'initialisation du ViewModel", e);
            Toast.makeText(this, R.string.error_initialization, Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Initialize views
        initializeViews();
        setupSaveButton();
    }

    private void initializeViews() {
        // TextInputEditText
        nameInput = findViewById(R.id.nameInput);
        emailInput = findViewById(R.id.emailInput);
        phoneInput = findViewById(R.id.phoneInput);

        // TextInputLayout
        nameLayout = (TextInputLayout) nameInput.getParent().getParent();
        emailLayout = (TextInputLayout) emailInput.getParent().getParent();
        phoneLayout = (TextInputLayout) phoneInput.getParent().getParent();

        if (nameInput == null || emailInput == null || phoneInput == null ||
                nameLayout == null || emailLayout == null || phoneLayout == null) {
            Log.e(TAG, "Une ou plusieurs vues sont null");
            Toast.makeText(this, R.string.error_initialization, Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void setupSaveButton() {
        MaterialButton saveButton = findViewById(R.id.saveButton);
        if (saveButton != null) {
            saveButton.setOnClickListener(v -> saveMember());
        } else {
            Log.e(TAG, "Le bouton de sauvegarde est null");
            Toast.makeText(this, R.string.error_initialization, Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void saveMember() {
        try {
            // Reset errors
            nameLayout.setError(null);
            emailLayout.setError(null);
            phoneLayout.setError(null);

            // Get input values
            String name = nameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();
            String phone = phoneInput.getText().toString().trim();

            // Validate input
            boolean isValid = true;

            if (TextUtils.isEmpty(name)) {
                nameLayout.setError(getString(R.string.error_field_required));
                isValid = false;
            }

            if (TextUtils.isEmpty(email)) {
                emailLayout.setError(getString(R.string.error_field_required));
                isValid = false;
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                emailLayout.setError(getString(R.string.error_invalid_email));
                isValid = false;
            }

            if (TextUtils.isEmpty(phone)) {
                phoneLayout.setError(getString(R.string.error_field_required));
                isValid = false;
            }

            if (!isValid) {
                return;
            }

            // Create and save member
            MemberEntity member = new MemberEntity(name, email, phone, null);
            memberViewModel.insert(member);

            // Show success message and finish
            Toast.makeText(this, R.string.member_added, Toast.LENGTH_SHORT).show();
            finish();

        } catch (Exception e) {
            Log.e(TAG, "Erreur lors de la sauvegarde du membre", e);
            Toast.makeText(this, R.string.error_save_member, Toast.LENGTH_LONG).show();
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