
package tn.clubconnect.app.model;

public class Attendance {

    private int id;
    private int userId;
    private int eventId;
    private String attendanceDate;
    private boolean present;

    public Attendance(int id, int userId, int eventId,
                      String attendanceDate, boolean present) {
        this.id = id;
        this.userId = userId;
        this.eventId = eventId;
        this.attendanceDate = attendanceDate;
        this.present = present;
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

    public String getAttendanceDate() {
        return attendanceDate;
    }

    public boolean isPresent() {
        return present;
    }

    public void setPresent(boolean present) {
        this.present = present;
    }
}
