
package tn.clubconnect.app.model;

public class Registration {

    private int id;
    private int userId;
    private int eventId;
    private String registrationDate;
    private String status;

    public Registration(int id, int userId, int eventId,
                        String registrationDate, String status) {
        this.id = id;
        this.userId = userId;
        this.eventId = eventId;
        this.registrationDate = registrationDate;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public int getEventId() {
        return eventId;
    }

    public String getRegistrationDate() {
        return registrationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
