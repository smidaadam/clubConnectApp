
package tn.clubconnect.app.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.ArrayList;

import tn.clubconnect.app.dao.AttendanceDAO;
import tn.clubconnect.app.model.Attendance;

public class AttendanceController {

    private final AttendanceDAO attendanceDAO;

    public AttendanceController(AttendanceDAO attendanceDAO) {
        this.attendanceDAO = attendanceDAO;
    }

    // Mark a member as present or absent
    public boolean markAttendance(int userId, int eventId, boolean present) {

        if (userId <= 0 || eventId <= 0) {
            return false;
        }

        String attendanceDate = new SimpleDateFormat(
                "yyyy-MM-dd HH:mm:ss",
                Locale.getDefault()
        ).format(new Date());

        Attendance attendance = new Attendance(
                0,
                userId,
                eventId,
                attendanceDate,
                present
        );

        return attendanceDAO.saveAttendance(attendance);
    }

    // Retrieve attendance records for an event
    public List<Attendance> getAttendanceByEvent(int eventId) {

        if (eventId <= 0) {
            return new ArrayList<>();
        }

        return attendanceDAO.getAttendanceByEvent(eventId);
    }
}
