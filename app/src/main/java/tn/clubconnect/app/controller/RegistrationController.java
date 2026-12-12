package tn.clubconnect.app.controller;

import java.util.List;
import java.util.ArrayList;
import java.util.List;
import tn.clubconnect.app.model.Registration;
import tn.clubconnect.app.dao.RegistrationDAO;
import tn.clubconnect.app.model.Registration;

public class RegistrationController {

    private RegistrationDAO registrationDAO;
    public List<String[]> getRegisteredMembersByEvent(int eventId) {

        if (eventId <= 0) {
            return new ArrayList<>();
        }

        return registrationDAO.getRegisteredMembersByEvent(eventId);
    }
    public List<Registration> getRegistrationsByUser(int userId) {

        if (userId <= 0) {
            return new ArrayList<>();
        }

        return registrationDAO.getRegistrationsByUser(userId);
    }
    public boolean isUserRegistered(int userId, int eventId) {

        if (userId <= 0 || eventId <= 0) {
            return false;
        }

        return registrationDAO.isUserRegistered(userId, eventId);
    }
    public RegistrationController(RegistrationDAO registrationDAO) {
        this.registrationDAO = registrationDAO;
    }

    public boolean registerMember(int userId, int eventId) {

        // Validate IDs
        if (userId <= 0 || eventId <= 0) {
            return false;
        }

        // Prevent duplicate registration
        if (registrationDAO.isUserRegistered(userId, eventId)) {
            return false;
        }

        // Get current registration date
        String registrationDate = new java.text.SimpleDateFormat(
                "yyyy-MM-dd HH:mm:ss",
                java.util.Locale.getDefault()
        ).format(new java.util.Date());

        // Create registration object
        Registration registration = new Registration(
                0,
                userId,
                eventId,
                registrationDate,
                "Registered"
        );

        // Save registration
        return registrationDAO.insertRegistration(registration);
    }
    public List<Registration> getRegistrationsByEvent(int eventId) {

        if (eventId <= 0) {
            return new java.util.ArrayList<>();
        }

        return registrationDAO.getRegistrationsByEvent(eventId);
    }
}