import java.util.*;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;

/**
 * A class for the appointment details
 * <p>
 * Purdue University -- CS18000 -- Fall 2023 -- Project 05 --
 *
 * @author Monish Muralicharan, Viswanaath Jayasankar, Zehui Su,
 * Shreya Ramamurthy, Charlie Smith
 * @version Nov 13, 2023
 */

public class Appointment {
    private String appointmentTitle;
    private String maxAttendees;
    private String date; // MM-DD-YYYY (10-12-23)
    private String startTime; // HH:MM (03:00)
    private String endTime; // HH:MM (04:00)
    private ArrayList<Customer> unapprovedBookings = new ArrayList<>();
    private ArrayList<Customer> approvedBookings = new ArrayList<>();
    private String lastModified;


    // Initialize the appointment details
    public Appointment(String appointmentTitle, String maxAttendees, String date, String startTime, String endTime) {
        this.appointmentTitle = appointmentTitle;
        this.maxAttendees = maxAttendees;
        this.startTime = startTime;
        this.endTime = endTime;
        this.date = date;
        this.unapprovedBookings = new ArrayList<>();
        this.approvedBookings = new ArrayList<>();
        this.lastModified = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        ; // Initialize with the current time

    }

    public synchronized String showDetails() {
        return "Appointment Title: " + appointmentTitle + "\n" +
                "Max Attendees: " + maxAttendees + "\n" +
                "Approved Bookings: " + approvedBookings.size() + "\n" +
                "Date: " + date + "\n" +
                "Start Time: " + startTime + "\n" +
                "End Time: " + endTime + "\n" +
                "Last Modified: " + lastModified + "\n";

    }

    // Check the time availability
    public boolean isTimeSlotAvailable(String start, String end, String date) {
        if (start.compareTo(endTime) >= 0 && end.compareTo(startTime) <= 0 && (date.equals(this.date))) {
            return true;
        }

        return false;

    }

    // Getter for the last modification timestamp
    public String getLastModified() {
        return lastModified;
    }

    public String getMaxAttendees() {
        return maxAttendees;
    }

    public String getAppointmentTitle() {
        return appointmentTitle;
    }

    public String getEndTime() {
        return endTime;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getDate() {
        return date;
    }

    public ArrayList<Customer> getUnapprovedBookings() {
        return unapprovedBookings;
    }

    public ArrayList<Customer> getApprovedBookings() {
        return approvedBookings;
    }

    public void addBooking(Customer customer) {
        unapprovedBookings.add(customer);
    }

    public void removeBooking(Customer customer) {
        unapprovedBookings.remove(customer);
    }
}
