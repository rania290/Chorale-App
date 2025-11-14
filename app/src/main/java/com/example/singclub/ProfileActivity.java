package com.example.singclub;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.example.singclub.data.entity.MemberEntity;
import com.example.singclub.viewmodel.MemberViewModel;

public class ProfileActivity extends AppCompatActivity {
    private EditText nameEditText, emailEditText, phoneEditText;
    private Button saveButton;
    private Button deleteButton;
    private MemberViewModel memberViewModel;
    private MemberEntity currentMember;
    private long memberId = -1; // Will be set if editing existing member

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Initialize UI components
        nameEditText = findViewById(R.id.editTextName);
        emailEditText = findViewById(R.id.editTextEmail);
        phoneEditText = findViewById(R.id.editTextPhone);
        saveButton = findViewById(R.id.buttonSave);
        deleteButton = findViewById(R.id.buttonDelete);

        // Initialize ViewModel
        memberViewModel = new ViewModelProvider(this).get(MemberViewModel.class);

        // Check if we're editing an existing member
        if (getIntent().hasExtra("member_id")) {
            memberId = getIntent().getLongExtra("member_id", -1);
            loadProfile(memberId);
            deleteButton.setVisibility(View.VISIBLE);
            deleteButton.setOnClickListener(v -> confirmDeleteMember());
        } else {
            deleteButton.setVisibility(View.GONE);
        }

        saveButton.setOnClickListener(v -> saveProfile());
    }

    private void loadProfile(long memberId) {
        memberViewModel.getMemberById(memberId).observe(this, member -> {
            if (member != null) {
                currentMember = member;
                nameEditText.setText(member.getName());
                emailEditText.setText(member.getEmail());
                phoneEditText.setText(member.getPhone());
            }
        });
    }

    private void saveProfile() {
        String name = nameEditText.getText().toString().trim();
        String email = emailEditText.getText().toString().trim();
        String phone = phoneEditText.getText().toString().trim();

        if (!validateInput(name, email, phone)) {
            return;
        }

        MemberEntity member;
        if (currentMember != null) {
            // Updating existing member
            currentMember.setName(name);
            currentMember.setEmail(email);
            currentMember.setPhone(phone);
            member = currentMember;
            memberViewModel.update(member);
        } else {
            // Adding new member
            member = new MemberEntity(name, email, phone, null);
            memberViewModel.insert(member);
        }

        Toast.makeText(this, "Profile saved successfully", Toast.LENGTH_SHORT).show();
        finish();
    }

    private boolean validateInput(String name, String email, String phone) {
        if (TextUtils.isEmpty(name)) {
            nameEditText.setError("Name is required");
            return false;
        }
        if (TextUtils.isEmpty(email)) {
            emailEditText.setError("Email is required");
            return false;
        }
        if (TextUtils.isEmpty(phone)) {
            phoneEditText.setError("Phone number is required");
            return false;
        }
        return true;
    }

    private void confirmDeleteMember() {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Supprimer le membre")
                .setMessage("Êtes-vous sûr de vouloir supprimer ce membre ?")
                .setPositiveButton("Oui", (dialog, which) -> deleteMember())
                .setNegativeButton("Non", null)
                .show();
    }

    private void deleteMember() {
        if (currentMember != null) {
            memberViewModel.delete(currentMember);
            Toast.makeText(this, "Membre supprimé", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}