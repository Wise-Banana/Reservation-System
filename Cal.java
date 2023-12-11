import javax.swing.*;
import java.util.*;
import java.time.LocalDateTime;

/**
 * A class for Calendar
 * <p>
 * Purdue University -- CS18000 -- Fall 2023 -- Project 05 --
 *
 * @author Monish Muralicharan, Viswanaath Jayasankar, Zehui Su,
 * Shreya Ramamurthy, Charlie Smith
 * @version Nov 13, 2023
 */

public class Cal {

    private String title;

    private String description;

    private ArrayList<Appointment> appointments;

    private LocalDateTime lastModified;

    //Initialize the calendar
    public Cal(String title, String description) {
        this.title = title;
        this.description = description;
        this.appointments = new ArrayList<>();
        this.lastModified = LocalDateTime.now();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getLastModified() {
        return lastModified;
    }

    public synchronized void addAppointment(Appointment appointment) {
        appointments.add(appointment);
        lastModified = LocalDateTime.now();
    }

    //Separate the approved and unapproved appointments
    public ArrayList<Appointment> getAppointments() {
        return appointments;
    }

    public synchronized String showCalendar() {
        StringBuilder details = new StringBuilder("Title: " + this.getTitle() + "\nDescription: " +
                this.getDescription() + "\nLast Modified: " + this.getLastModified() + "\n\n");
        for (Appointment appointment : this.appointments) {
            details.append(appointment.showDetails() + "\n");
        }
        JOptionPane.showMessageDialog(null, details.toString());
        return details.toString();
    }

    public void removeApprovedAppointment(Appointment appointment) {
        appointments.remove(appointment);
    }

    //write a hello world method


}
