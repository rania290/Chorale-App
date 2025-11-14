package com.example.singclub.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.singclub.R;
import com.example.singclub.EventDetailActivity;
import com.example.singclub.data.EventData;
import java.util.List;

public class SimpleEventAdapter extends RecyclerView.Adapter<SimpleEventAdapter.EventViewHolder> {
    private List<EventData.Event> events;
    private Context context;

    public SimpleEventAdapter(List<EventData.Event> events, Context context) {
        this.events = events;
        this.context = context;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_event_simple, parent, false);
        return new EventViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {
        EventData.Event event = events.get(position);
        holder.titleText.setText(event.getTitle());
        holder.dateTimeText.setText(event.getDate() + " à " + event.getTime());
        holder.locationText.setText(event.getLocation());
        holder.typeText.setText(event.getType());

        // Ajouter le clic sur l'événement
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, EventDetailActivity.class);
            intent.putExtra("event_index", position);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return events != null ? events.size() : 0;
    }

    public void updateEvents(List<EventData.Event> newEvents) {
        this.events = newEvents;
        notifyDataSetChanged();
    }

    static class EventViewHolder extends RecyclerView.ViewHolder {
        TextView titleText;
        TextView dateTimeText;
        TextView locationText;
        TextView typeText;

        EventViewHolder(View itemView) {
            super(itemView);
            titleText = itemView.findViewById(R.id.event_title);
            dateTimeText = itemView.findViewById(R.id.event_date_time);
            locationText = itemView.findViewById(R.id.event_location);
            typeText = itemView.findViewById(R.id.event_type);
        }
    }
}
