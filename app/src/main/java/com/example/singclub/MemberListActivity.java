package com.example.singclub;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.singclub.adapter.MemberAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;

import com.example.singclub.data.entity.MemberEntity;
import com.example.singclub.viewmodel.MemberViewModel;

import java.util.ArrayList;

public class MemberListActivity extends AppCompatActivity implements MemberAdapter.OnMemberClickListener {
    private RecyclerView recyclerView;
    private MemberAdapter adapter;
    private MemberViewModel memberViewModel;
    private FloatingActionButton fabAddMember;
    private static final String CHANNEL_ID = "member_notifications";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member_list);

        createNotificationChannel();

        // Configuration de la toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Liste des membres");
        }

        // Initialisation des vues
        recyclerView = findViewById(R.id.membersRecyclerView);
        fabAddMember = findViewById(R.id.fabAddMember);

        // Initialize ViewModel
        memberViewModel = new ViewModelProvider(this).get(MemberViewModel.class);

        // Configure RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MemberAdapter(new ArrayList<>(), this);
        recyclerView.setAdapter(adapter);

        // Observe members
        memberViewModel.getAllMembers().observe(this, members -> {
            adapter.updateMembers(members);
            if (members.isEmpty()) {
                Snackbar.make(recyclerView,
                        "Aucun membre pour le moment. Cliquez sur + pour en ajouter.",
                        Snackbar.LENGTH_LONG).show();
            }
        });

        // Configure FAB
        fabAddMember.setOnClickListener(v -> {
            //  Création d'une intention pour lancer AddMemberActivity
            Intent intent = new Intent(this, AddMemberActivity.class);
            startActivity(intent);
        });
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Notifications membres";
            String description = "Notifications concernant les membres du club";
            int importance = NotificationManager.IMPORTANCE_DEFAULT;
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);
            channel.enableLights(true);
            channel.setLightColor(getResources().getColor(R.color.primary, null));
            channel.enableVibration(true);

            NotificationManager notificationManager = getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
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

    @Override
    public void onMemberClick(MemberEntity member) {
        Intent intent = new Intent(this, ProfileActivity.class);
        intent.putExtra("member_id", member.getId());
        startActivity(intent);
    }
}