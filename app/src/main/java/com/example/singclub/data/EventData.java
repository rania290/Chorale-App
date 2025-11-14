package com.example.singclub.data;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

public class EventData {
    private static EventData instance;
    private List<Event> events;
    private EventStorage eventStorage;
    private Context context;

    private EventData() {
        events = new ArrayList<>();
    }

    public static EventData getInstance() {
        if (instance == null) {
            instance = new EventData();
        }
        return instance;
    }

    public void initialize(Context context) {
        this.context = context;
        this.eventStorage = new EventStorage(context);
        loadEventsFromStorage();
    }

    public List<Event> getEvents() {
        return events;
    }

    public void addEvent(Event event) {
        events.add(event);
        saveEventsToStorage();
    }

    public void removeEvent(int index) {
        if (index >= 0 && index < events.size()) {
            events.remove(index);
            saveEventsToStorage();
        }
    }

    private void saveEventsToStorage() {
        if (eventStorage != null) {
            eventStorage.saveEvents(events);
        }
    }

    private void loadEventsFromStorage() {
        if (eventStorage != null) {
            events = eventStorage.loadEvents();
        }
    }

    public static class Event {
        private String title;
        private String description;
        private String date;
        private String time;
        private String location;
        private String type;

        public Event(String title, String description, String date, String time, String location, String type) {
            this.title = title;
            this.description = description;
            this.date = date;
            this.time = time;
            this.location = location;
            this.type = type;
        }

        // Getters
        public String getTitle() {
            return title;
        }

        public String getDescription() {
            return description;
        }

        public String getDate() {
            return date;
        }

        public String getTime() {
            return time;
        }

        public String getLocation() {
            return location;
        }

        public String getType() {
            return type;
        }
    }
}
