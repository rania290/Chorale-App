package com.example.singclub.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.singclub.R;
import com.example.singclub.data.entity.PaymentEntity;
import com.google.android.material.chip.Chip;
import java.util.List;

public class PaymentAdapter extends RecyclerView.Adapter<PaymentAdapter.PaymentViewHolder> {
    private List<PaymentEntity> payments;
    private final MemberNameProvider memberNameProvider;

    public interface MemberNameProvider {
        String getMemberName(long memberId);
    }

    public interface OnPaymentClickListener {
        void onPaymentClick(PaymentEntity payment);
    }

    private OnPaymentClickListener clickListener;

    public void setOnPaymentClickListener(OnPaymentClickListener listener) {
        this.clickListener = listener;
    }

    public PaymentAdapter(List<PaymentEntity> payments, MemberNameProvider memberNameProvider) {
        this.payments = payments;
        this.memberNameProvider = memberNameProvider;
    }

    @NonNull
    @Override
    public PaymentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_payment, parent, false);
        return new PaymentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PaymentViewHolder holder, int position) {
        PaymentEntity payment = payments.get(position);
        holder.memberText.setText(memberNameProvider.getMemberName(payment.getMemberId()));
        holder.typeText.setText(payment.getType());
        holder.amountText.setText(String.format("%.2f dt", payment.getAmount()));
        holder.dateText.setText(payment.getDate());
        holder.statusChip.setText(payment.getStatus());
        holder.commentText.setText(payment.getComment());
        
        // Définir la couleur du chip selon le statut
        if (payment.getStatus().equalsIgnoreCase("Payé")) {
            holder.statusChip.setChipBackgroundColorResource(R.color.success);
        } else if (payment.getStatus().equalsIgnoreCase("En attente")) {
            holder.statusChip.setChipBackgroundColorResource(R.color.warning);
        } else if (payment.getStatus().equalsIgnoreCase("Annulé")) {
            holder.statusChip.setChipBackgroundColorResource(R.color.error);
        } else {
            holder.statusChip.setChipBackgroundColorResource(R.color.info);
        }
        
        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null)
                clickListener.onPaymentClick(payment);
        });
    }

    @Override
    public int getItemCount() {
        return payments != null ? payments.size() : 0;
    }

    public void updatePayments(List<PaymentEntity> newPayments) {
        this.payments = newPayments;
        notifyDataSetChanged();
    }

    static class PaymentViewHolder extends RecyclerView.ViewHolder {
        TextView memberText, typeText, amountText, dateText, commentText;
        Chip statusChip;

        PaymentViewHolder(View itemView) {
            super(itemView);
            memberText = itemView.findViewById(R.id.payment_member);
            typeText = itemView.findViewById(R.id.payment_type);
            amountText = itemView.findViewById(R.id.payment_amount);
            dateText = itemView.findViewById(R.id.payment_date);
            statusChip = itemView.findViewById(R.id.payment_status_badge);
            commentText = itemView.findViewById(R.id.payment_comment);
        }
    }
}