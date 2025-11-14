package com.example.singclub.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.singclub.R;
import com.example.singclub.data.entity.MemberEntity;
import java.util.List;

public class MemberAdapter extends RecyclerView.Adapter<MemberAdapter.MemberViewHolder> {
    private List<MemberEntity> members;
    private final OnMemberClickListener listener;

    public interface OnMemberClickListener {
        void onMemberClick(MemberEntity member);
    }

    public MemberAdapter(List<MemberEntity> members, OnMemberClickListener listener) {
        this.members = members;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MemberViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_member, parent, false);
        return new MemberViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MemberViewHolder holder, int position) {
        MemberEntity member = members.get(position);
        holder.nameTextView.setText(member.getName());
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onMemberClick(member);
            }
        });
    }

    @Override
    public int getItemCount() {
        return members.size();
    }

    public void updateMembers(List<MemberEntity> newMembers) {
        this.members = newMembers;
        notifyDataSetChanged();
    }

    static class MemberViewHolder extends RecyclerView.ViewHolder {
        TextView nameTextView;

        MemberViewHolder(View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.member_name);
        }
    }
}