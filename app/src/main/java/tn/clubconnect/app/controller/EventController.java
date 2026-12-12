
package tn.clubconnect.app.controller;

import java.util.List;

import tn.clubconnect.app.dao.EventDAO;
import tn.clubconnect.app.model.Event;

public class EventController {

    private EventDAO eventDAO;

    public EventController(EventDAO eventDAO) {
        this.eventDAO = eventDAO;
    }

    // Create an event
    public boolean createEvent(Event event) {

        if (event == null) {
            return false;
        }

        if (event.getTitle() == null ||
                event.getTitle().trim().isEmpty()) {
            return false;
        }

        if (event.getDate() == null ||
                event.getDate().trim().isEmpty()) {
            return false;
        }

        if (event.getTime() == null ||
                event.getTime().trim().isEmpty()) {
            return false;
        }

        if (event.getLocation() == null ||
                event.getLocation().trim().isEmpty()) {
            return false;
        }

        return eventDAO.insertEvent(event);
    }

    // Retrieve all events
    public List<Event> getAllEvents() {
        return eventDAO.getAllEvents();
    }

    // Update an event
    public boolean updateEvent(Event event) {

        if (event == null || event.getId() <= 0) {
            return false;
        }

        if (event.getTitle() == null ||
                event.getTitle().trim().isEmpty()) {
            return false;
        }

        return eventDAO.updateEvent(event);
    }

    // Delete an event
    public boolean deleteEvent(int eventId) {

        if (eventId <= 0) {
            return false;
        }

        return eventDAO.deleteEvent(eventId);
    }
    // Retrieve one event by ID
    public Event getEventById(int eventId) {

        if (eventId <= 0) {
            return null;
        }

        return eventDAO.getEventById(eventId);
    }
}
