package com.example.singclub;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.singclub.adapter.PaymentAdapter;
import com.example.singclub.data.entity.MemberEntity;
import com.example.singclub.data.entity.PaymentEntity;
import com.example.singclub.viewmodel.MemberViewModel;
import com.example.singclub.viewmodel.PaymentViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import android.app.AlertDialog;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import android.app.DatePickerDialog;
import java.util.Calendar;

public class FinanceActivity extends AppCompatActivity {
    private PaymentViewModel paymentViewModel;
    private MemberViewModel memberViewModel;
    private PaymentAdapter paymentAdapter;
    private Map<Long, String> memberNames = new HashMap<>();
    private Spinner spinnerFilterMember;
    private long selectedMemberId = -1; // -1 = tous les membres

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_finance);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Gestion des Finances");
        }

        RecyclerView recyclerView = findViewById(R.id.paymentsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        paymentAdapter = new PaymentAdapter(List.of(),
                memberId -> memberNames.getOrDefault(memberId, "Membre inconnu"));
        recyclerView.setAdapter(paymentAdapter);
        paymentAdapter.setOnPaymentClickListener(this::showPaymentOptionsMenu);

        paymentViewModel = new ViewModelProvider(this).get(PaymentViewModel.class);
        memberViewModel = new ViewModelProvider(this).get(MemberViewModel.class);

        spinnerFilterMember = findViewById(R.id.spinnerFilterMember);

        // Mettre à jour le spinner de filtre quand la liste des membres change
        memberViewModel.getAllMembers().observe(this, members -> {
            memberNames.clear();
            java.util.List<String> memberNamesList = new java.util.ArrayList<>();
            memberNamesList.add("Tous les membres");
            for (MemberEntity m : members) {
                memberNames.put(m.getId(), m.getName());
                memberNamesList.add(m.getName());
            }
            ArrayAdapter<String> filterAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,
                    memberNamesList);
            filterAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerFilterMember.setAdapter(filterAdapter);
            paymentAdapter.notifyDataSetChanged();
        });

        spinnerFilterMember.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    selectedMemberId = -1;
                    paymentViewModel.getAllPayments().observe(FinanceActivity.this,
                            payments -> paymentAdapter.updatePayments(payments));
                } else {
                    String selectedName = (String) parent.getItemAtPosition(position);
                    for (Map.Entry<Long, String> entry : memberNames.entrySet()) {
                        if (entry.getValue().equals(selectedName)) {
                            selectedMemberId = entry.getKey();
                            break;
                        }
                    }
                    paymentViewModel.getPaymentsByMember(selectedMemberId).observe(FinanceActivity.this,
                            payments -> paymentAdapter.updatePayments(payments));
                }
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
            }
        });

        // Charger les membres pour afficher leur nom dans la liste des paiements
        memberViewModel.getAllMembers().observe(this, members -> {
            memberNames.clear();
            for (MemberEntity m : members) {
                memberNames.put(m.getId(), m.getName());
            }
            paymentAdapter.notifyDataSetChanged();
        });

        // Observer la liste des paiements
        paymentViewModel.getAllPayments().observe(this, payments -> {
            paymentAdapter.updatePayments(payments);
        });

        FloatingActionButton fab = findViewById(R.id.fabAddPayment);
        fab.setOnClickListener(v -> showAddPaymentDialog());
    }

    private void showAddPaymentDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_payment, null);
        Spinner spinnerMember = dialogView.findViewById(R.id.spinnerMember);
        Spinner spinnerType = dialogView.findViewById(R.id.spinnerType);
        EditText editTextAmount = dialogView.findViewById(R.id.editTextAmount);
        EditText editTextDate = dialogView.findViewById(R.id.editTextDate);
        EditText editTextStatus = dialogView.findViewById(R.id.editTextStatus);
        EditText editTextComment = dialogView.findViewById(R.id.editTextComment);

        // Date picker
        editTextDate.setOnClickListener(v -> openDatePicker(editTextDate));

        // Remplir le spinner des membres
        List<String> memberNamesList = memberNames.isEmpty() ? List.of("Aucun membre")
                : new java.util.ArrayList<>(memberNames.values());
        ArrayAdapter<String> memberAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,
                memberNamesList);
        memberAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMember.setAdapter(memberAdapter);

        // Remplir le spinner du type de paiement
        String[] types = { "inscription", "mensuel" };
        ArrayAdapter<String> typeAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, types);
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerType.setAdapter(typeAdapter);

        new AlertDialog.Builder(this)
                .setTitle("Ajouter un paiement")
                .setView(dialogView)
                .setPositiveButton("Ajouter", (dialog, which) -> {
                    // Validation et insertion
                    String memberName = (String) spinnerMember.getSelectedItem();
                    String type = (String) spinnerType.getSelectedItem();
                    String amountStr = editTextAmount.getText().toString().trim();
                    String date = editTextDate.getText().toString().trim();
                    String status = editTextStatus.getText().toString().trim();
                    String comment = editTextComment.getText().toString().trim();

                    if (memberName == null || memberName.isEmpty() || memberNames.isEmpty()) {
                        Toast.makeText(this, "Sélectionnez un membre", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (type == null || type.isEmpty()) {
                        Toast.makeText(this, "Sélectionnez un type de paiement", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (amountStr.isEmpty()) {
                        Toast.makeText(this, "Entrez un montant", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (date.isEmpty()) {
                        Toast.makeText(this, "Entrez une date", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    double amount;
                    try {
                        amount = Double.parseDouble(amountStr);
                    } catch (NumberFormatException e) {
                        Toast.makeText(this, "Montant invalide", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    long memberId = -1;
                    for (Map.Entry<Long, String> entry : memberNames.entrySet()) {
                        if (entry.getValue().equals(memberName)) {
                            memberId = entry.getKey();
                            break;
                        }
                    }
                    if (memberId == -1) {
                        Toast.makeText(this, "Membre introuvable", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    PaymentEntity payment = new PaymentEntity(memberId, amount, type, date, status, comment);
                    paymentViewModel.insert(payment);
                    Toast.makeText(this, "Paiement ajouté", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void showPaymentOptionsMenu(PaymentEntity payment) {
        PopupMenu popup = new PopupMenu(this, findViewById(R.id.paymentsRecyclerView));
        popup.getMenu().add("Modifier");
        popup.getMenu().add("Supprimer");
        popup.setOnMenuItemClickListener(item -> {
            if (item.getTitle().equals("Supprimer")) {
                new AlertDialog.Builder(this)
                        .setTitle("Supprimer le paiement")
                        .setMessage("Voulez-vous vraiment supprimer ce paiement ?")
                        .setPositiveButton("Oui", (d, w) -> {
                            paymentViewModel.delete(payment);
                            Toast.makeText(this, "Paiement supprimé", Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("Non", null)
                        .show();
                return true;
            } else if (item.getTitle().equals("Modifier")) {
                showEditPaymentDialog(payment);
                return true;
            }
            return false;
        });
        popup.show();
    }

    private void showEditPaymentDialog(PaymentEntity payment) {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_payment, null);
        Spinner spinnerMember = dialogView.findViewById(R.id.spinnerMember);
        Spinner spinnerType = dialogView.findViewById(R.id.spinnerType);
        EditText editTextAmount = dialogView.findViewById(R.id.editTextAmount);
        EditText editTextDate = dialogView.findViewById(R.id.editTextDate);
        EditText editTextStatus = dialogView.findViewById(R.id.editTextStatus);
        EditText editTextComment = dialogView.findViewById(R.id.editTextComment);

        // Date picker
        editTextDate.setOnClickListener(v -> openDatePicker(editTextDate));

        // Remplir le spinner des membres
        List<String> memberNamesList = memberNames.isEmpty() ? List.of("Aucun membre")
                : new java.util.ArrayList<>(memberNames.values());
        ArrayAdapter<String> memberAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,
                memberNamesList);
        memberAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMember.setAdapter(memberAdapter);
        String currentMemberName = memberNames.get(payment.getMemberId());
        if (currentMemberName != null)
            spinnerMember.setSelection(memberNamesList.indexOf(currentMemberName));

        String[] types = { "inscription", "mensuel" };
        ArrayAdapter<String> typeAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, types);
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerType.setAdapter(typeAdapter);
        spinnerType.setSelection(payment.getType().equals("mensuel") ? 1 : 0);

        editTextAmount.setText(String.valueOf(payment.getAmount()));
        editTextDate.setText(payment.getDate());
        editTextStatus.setText(payment.getStatus());
        editTextComment.setText(payment.getComment());

        new AlertDialog.Builder(this)
                .setTitle("Modifier le paiement")
                .setView(dialogView)
                .setPositiveButton("Enregistrer", (dialog, which) -> {
                    String memberName = (String) spinnerMember.getSelectedItem();
                    String type = (String) spinnerType.getSelectedItem();
                    String amountStr = editTextAmount.getText().toString().trim();
                    String date = editTextDate.getText().toString().trim();
                    String status = editTextStatus.getText().toString().trim();
                    String comment = editTextComment.getText().toString().trim();

                    if (memberName == null || memberName.isEmpty() || memberNames.isEmpty()) {
                        Toast.makeText(this, "Sélectionnez un membre", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (type == null || type.isEmpty()) {
                        Toast.makeText(this, "Sélectionnez un type de paiement", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (amountStr.isEmpty()) {
                        Toast.makeText(this, "Entrez un montant", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (date.isEmpty()) {
                        Toast.makeText(this, "Entrez une date", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    double amount;
                    try {
                        amount = Double.parseDouble(amountStr);
                    } catch (NumberFormatException e) {
                        Toast.makeText(this, "Montant invalide", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    long memberId = -1;
                    for (Map.Entry<Long, String> entry : memberNames.entrySet()) {
                        if (entry.getValue().equals(memberName)) {
                            memberId = entry.getKey();
                            break;
                        }
                    }
                    if (memberId == -1) {
                        Toast.makeText(this, "Membre introuvable", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    payment.setMemberId(memberId);
                    payment.setType(type);
                    payment.setAmount(amount);
                    payment.setDate(date);
                    payment.setStatus(status);
                    payment.setComment(comment);
                    paymentViewModel.update(payment);
                    Toast.makeText(this, "Paiement modifié", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void openDatePicker(EditText target) {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    String formatted = String.format(java.util.Locale.getDefault(), "%02d/%02d/%04d", dayOfMonth,
                            month + 1, year);
                    target.setText(formatted);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));
        dialog.show();
    }
}