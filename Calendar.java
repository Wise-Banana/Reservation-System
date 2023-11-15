import java.util.*;
import java.time.LocalDateTime;

/**
 * A class for Calendar
 *
 * Purdue University -- CS18000 -- Fall 2023 -- Project 04 --
 *
 * @author Monish Muralicharan, Viswanaath Jayasankar, Zehui Su,
 * Shreya Ramamurthy, Charlie Smith
 * @version Nov 13, 2023
 */

public class Calendar {

    private String title;

    private String description;

    private ArrayList<AppointmentDetails> appointments;


    private LocalDateTime lastModified;

    //Initialize the calendar
    public Calendar(String title, String description) {
        this.title = title;
        this.description = description;
        this.appointments = new ArrayList<>();
        this.lastModified = LocalDateTime.now();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getLastModified() {
        return lastModified;
    }

    public void addAppointment(AppointmentDetails appointment) {
        appointments.add(appointment);
        lastModified = LocalDateTime.now();
    }

    //Separate the approved and unapproved appointments
    public ArrayList<AppointmentDetails> getAppointments() {
        return appointments;
    }

    public String showCalendar() {
        StringBuilder details = new StringBuilder("Title: " + this.getTitle() + "\nDescription: " + this.getDescription() + "\nLast Modified: " + this.getLastModified() + "\n");
        for (AppointmentDetails appointment : this.appointments) {
            details.append(appointment.showDetails());
        }
        return details.toString();
    }

    public void removeApprovedAppointment(AppointmentDetails appointment){
        appointments.remove(appointment);
    }

}
