package com.example.singclub.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.singclub.R;
import com.example.singclub.data.entity.EventEntity;
import com.google.android.material.card.MaterialCardView;

public class EventAdapter extends ListAdapter<EventEntity, EventAdapter.EventViewHolder> {
    private final Context context;
    private OnEventListener listener;

    public interface OnEventListener {
        void onEventClick(EventEntity event);

        void onMoreOptionsClick(EventEntity event, View view);
    }

    private static final DiffUtil.ItemCallback<EventEntity> DIFF_CALLBACK = new DiffUtil.ItemCallback<EventEntity>() {
        @Override
        public boolean areItemsTheSame(@NonNull EventEntity oldItem, @NonNull EventEntity newItem) {
            return oldItem.getId() == newItem.getId();
        }

        @Override
        public boolean areContentsTheSame(@NonNull EventEntity oldItem, @NonNull EventEntity newItem) {
            return oldItem.getTitle().equals(newItem.getTitle()) &&
                    oldItem.getDate().equals(newItem.getDate()) &&
                    oldItem.getTime().equals(newItem.getTime()) &&
                    oldItem.getLocation().equals(newItem.getLocation()) &&
                    oldItem.getType().equals(newItem.getType());
        }
    };

    public EventAdapter(Context context) {
        super(DIFF_CALLBACK);
        this.context = context;
    }

    public void setOnEventListener(OnEventListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public EventAdapter.EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_event, parent, false);
        return new EventAdapter.EventViewHolder(view, listener);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {
        EventEntity event = getItem(position);
        if (event != null) {
            holder.bind(event);
        }
    }

    public static class EventViewHolder extends RecyclerView.ViewHolder {
        private final MaterialCardView cardView;
        private final TextView titleText;
        private final TextView dateText;
        private final TextView locationText;
        private final ImageView typeIcon;
        private final ImageView moreOptions;
        private OnEventListener listener;
        private EventEntity event;

        EventViewHolder(@NonNull View itemView, OnEventListener listener) {
            super(itemView);
            this.listener = listener;
            cardView = itemView.findViewById(R.id.event_card);
            titleText = itemView.findViewById(R.id.event_title);
            dateText = itemView.findViewById(R.id.event_date);
            locationText = itemView.findViewById(R.id.event_location);
            typeIcon = itemView.findViewById(R.id.event_type_icon);
            moreOptions = itemView.findViewById(R.id.more_options);

            cardView.setOnClickListener(v -> handleEventClick());
            moreOptions.setOnClickListener(v -> handleMoreOptionsClick());
        }

        void bind(EventEntity event) {
            this.event = event;
            titleText.setText(event.getTitle());
            dateText.setText(String.format("%s %s", event.getDate(), event.getTime()));
            locationText.setText(event.getLocation());
            typeIcon.setImageResource(getIconResource(event.getType()));
        }

        private void handleEventClick() {
            if (listener != null && event != null) {
                listener.onEventClick(event);
            }
        }

        private void handleMoreOptionsClick() {
            if (listener != null && event != null) {
                listener.onMoreOptionsClick(event, moreOptions);
            }
        }

        private int getIconResource(String type) {
            if (type == null) {
                return R.drawable.ic_event;
            }
            switch (type.toLowerCase()) {
                case "concert":
                    return R.drawable.ic_event;
                case "répétition":
                    return R.drawable.ic_music_note;
                case "audition":
                    return R.drawable.ic_music_note;
                default:
                    return R.drawable.ic_event;
            }
        }
    }
}