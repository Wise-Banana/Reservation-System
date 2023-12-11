import javax.swing.*;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;
import java.util.Scanner;

/**
 * A class for customer extending User
 * <p>
 * Purdue University -- CS18000 -- Fall 2023 -- Project 05 --
 *
 * @author Monish Muralicharan, Viswanaath Jayasankar, Zehui Su,
 * Shreya Ramamurthy, Charlie Smith
 * @version Nov 13, 2023
 */

public class Customer {
    private String role = "Customer";
    private String name;
    private String username;
    private String password;
    private ArrayList<Appointment> unApprovedAppointments = new ArrayList<>();
    private ArrayList<Appointment> approvedAppointments = new ArrayList<>();

    public Customer(String username, String password, String name) {
        this.username = username;
        this.password = password;
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public ArrayList<Appointment> getUnApprovedAppointments() {
        return unApprovedAppointments;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void addAppointment(Appointment appointment) {
        approvedAppointments.add(appointment);
    }

    public void addUnapprovedAppointment(Appointment appointment) {
        unApprovedAppointments.add(appointment);
    }

    // Make the appointments
    public synchronized void makeAppointment(ArrayList<Seller> sellers) {

        ArrayList<String> options = new ArrayList<>();
        int incr1 = 1;
        for (Seller seller : sellers) {
            options.add("Seller #" + incr1 + ": " + seller.getName());
            incr1++;
        }
        String[] sellerChoices = new String[options.size()];
        sellerChoices = options.toArray(sellerChoices);
        String sellerChoice = (String) JOptionPane.showInputDialog(null, "Choose the seller:",
                "Seller", JOptionPane.QUESTION_MESSAGE,
                null, sellerChoices, sellerChoices[0]);
        int sellerNum = options.indexOf(sellerChoice);
        Seller seller = sellers.get(sellerNum);

        ArrayList<String> options2 = new ArrayList<>();
        incr1 = 1;
        for (Store store : seller.getStores()) {
            options2.add("Store #" + incr1 + ": " + store.getName());
            incr1++;
        }
        String[] storeChoices = new String[options2.size()];
        storeChoices = options2.toArray(storeChoices);
        String storeChoice = (String) JOptionPane.showInputDialog(null, "Choose the store:",
                "Store", JOptionPane.QUESTION_MESSAGE,
                null, storeChoices, storeChoices[0]);
        int storeNum = options2.indexOf(storeChoice);
        Store store = seller.getStores().get(storeNum);

        ArrayList<String> options3 = new ArrayList<>();
        incr1 = 1;
        for (Cal calendar : store.getCalendars()) {
            options3.add("Calendar #" + incr1 + ": " + calendar.getTitle());
            incr1++;
        }
        String[] calendarChoices = new String[options3.size()];
        calendarChoices = options3.toArray(calendarChoices);
        String calendarChoice = (String) JOptionPane.showInputDialog(null,
                "Choose the calendar:",
                "Calendar", JOptionPane.QUESTION_MESSAGE,
                null, calendarChoices, calendarChoices[0]);
        int calendarNum = options3.indexOf(calendarChoice);
        Cal calendar = store.getCalendars().get(calendarNum);

        ArrayList<String> options4 = new ArrayList<>();
        incr1 = 1;
        for (Appointment appt : calendar.getAppointments()) {
            options4.add("Appointment #" + incr1 + ": " + appt.getAppointmentTitle());
            incr1++;
        }
        String[] appointmentChoices = new String[options4.size()];
        appointmentChoices = options4.toArray(appointmentChoices);
        String appointmentChoice = (String) JOptionPane.showInputDialog(null,
                "Choose the appointment:",
                "Appointment", JOptionPane.QUESTION_MESSAGE,
                null, appointmentChoices, appointmentChoices[0]);
        int appointmentNum = options4.indexOf(appointmentChoice);
        Appointment appointment = calendar.getAppointments().get(appointmentNum);

        appointment.addBooking(this);

        JOptionPane.showMessageDialog(null, "Successfully made appointment", "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public void cancelSpecificAppointment(Appointment appointment, ArrayList<Seller> sellers) {
        for (Appointment appt : unApprovedAppointments) {
            if (appt.equals(appointment)) {
                unApprovedAppointments.remove(appt);
            }
        }
        for (Appointment appt : approvedAppointments) {
            if (appt.equals(appointment)) {
                approvedAppointments.remove(appt);
            }
        }
    }

    // Cancel the appointments
    public void cancelAppointment(ArrayList<Seller> sellers) {
        ArrayList<String> options = new ArrayList<>();
        int incr1 = 1;
        for (Seller seller : sellers) {
            options.add("Seller #" + incr1 + ": " + seller.getName());
            incr1++;
        }
        String[] sellerChoices = new String[options.size()];
        sellerChoices = options.toArray(sellerChoices);
        String sellerChoice = (String) JOptionPane.showInputDialog(null, "Choose the seller:",
                "Seller", JOptionPane.QUESTION_MESSAGE,
                null, sellerChoices, sellerChoices[0]);
        int sellerNum = options.indexOf(sellerChoice);
        Seller seller = sellers.get(sellerNum);

        ArrayList<String> options2 = new ArrayList<>();
        incr1 = 1;
        for (Store store : seller.getStores()) {
            options2.add("Store #" + incr1 + ": " + store.getName());
            incr1++;
        }
        String[] storeChoices = new String[options2.size()];
        storeChoices = options2.toArray(storeChoices);
        String storeChoice = (String) JOptionPane.showInputDialog(null, "Choose the store:",
                "Store", JOptionPane.QUESTION_MESSAGE,
                null, storeChoices, storeChoices[0]);
        int storeNum = options2.indexOf(storeChoice);
        Store store = seller.getStores().get(storeNum);

        ArrayList<String> options3 = new ArrayList<>();
        incr1 = 1;
        for (Cal calendar : store.getCalendars()) {
            options3.add("Calendar #" + incr1 + ": " + calendar.getTitle());
            incr1++;
        }
        String[] calendarChoices = new String[options3.size()];
        calendarChoices = options3.toArray(calendarChoices);
        String calendarChoice = (String) JOptionPane.showInputDialog(null,
                "Choose the calendar:",
                "Calendar", JOptionPane.QUESTION_MESSAGE,
                null, calendarChoices, calendarChoices[0]);
        int calendarNum = options3.indexOf(calendarChoice);
        Cal calendar = store.getCalendars().get(calendarNum);

        ArrayList<String> options4 = new ArrayList<>();
        incr1 = 1;
        for (Appointment appt : calendar.getAppointments()) {
            options4.add("Appointment #" + incr1 + ": " + appt.getAppointmentTitle());
            incr1++;
        }
        String[] appointmentChoices = new String[options4.size()];
        appointmentChoices = options4.toArray(appointmentChoices);
        String appointmentChoice = (String) JOptionPane.showInputDialog(null,
                "Choose the appointment:",
                "Appointment", JOptionPane.QUESTION_MESSAGE,
                null, appointmentChoices, appointmentChoices[0]);
        int appointmentNum = options4.indexOf(appointmentChoice);
        Appointment appointment = calendar.getAppointments().get(appointmentNum);

        appointment.removeBooking(this);

        JOptionPane.showMessageDialog(null, "Successfully cancelled appointment",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // Reschedule the appointments
    public synchronized void reschedule(ArrayList<Seller> sellers) {
        JOptionPane.showMessageDialog(null, "Choose the appointment you wish to move: ",
                "Information", JOptionPane.INFORMATION_MESSAGE);

        // User chooses old appointment

        ArrayList<String> options = new ArrayList<>();
        int incr1 = 1;
        for (Seller seller : sellers) {
            options.add("Seller #" + incr1 + ": " + seller.getName());
            incr1++;
        }
        String[] sellerChoices = new String[options.size()];
        sellerChoices = options.toArray(sellerChoices);
        String sellerChoice = (String) JOptionPane.showInputDialog(null, "Choose the seller:",
                "Seller", JOptionPane.QUESTION_MESSAGE,
                null, sellerChoices, sellerChoices[0]);
        int sellerNum = options.indexOf(sellerChoice);
        Seller seller = sellers.get(sellerNum);

        ArrayList<String> options2 = new ArrayList<>();
        incr1 = 1;
        for (Store store : seller.getStores()) {
            options2.add("Store #" + incr1 + ": " + store.getName());
            incr1++;
        }
        String[] storeChoices = new String[options2.size()];
        storeChoices = options2.toArray(storeChoices);
        String storeChoice = (String) JOptionPane.showInputDialog(null, "Choose the store:",
                "Store", JOptionPane.QUESTION_MESSAGE,
                null, storeChoices, storeChoices[0]);
        int storeNum = options2.indexOf(storeChoice);
        Store store = seller.getStores().get(storeNum);

        ArrayList<String> options3 = new ArrayList<>();
        incr1 = 1;
        for (Cal calendar : store.getCalendars()) {
            options3.add("Calendar #" + incr1 + ": " + calendar.getTitle());
            incr1++;
        }
        String[] calendarChoices = new String[options3.size()];
        calendarChoices = options3.toArray(calendarChoices);
        String calendarChoice = (String) JOptionPane.showInputDialog(null,
                "Choose the calendar:",
                "Calendar", JOptionPane.QUESTION_MESSAGE,
                null, calendarChoices, calendarChoices[0]);
        int calendarNum = options3.indexOf(calendarChoice);
        Cal calendar = store.getCalendars().get(calendarNum);

        ArrayList<String> options4 = new ArrayList<>();
        incr1 = 1;
        for (Appointment appt : calendar.getAppointments()) {
            options4.add("Appointment #" + incr1 + ": " + appt.getAppointmentTitle());
            incr1++;
        }
        String[] appointmentChoices = new String[options4.size()];
        appointmentChoices = options4.toArray(appointmentChoices);
        String appointmentChoice = (String) JOptionPane.showInputDialog(null,
                "Choose the appointment:",
                "Appointment", JOptionPane.QUESTION_MESSAGE,
                null, appointmentChoices, appointmentChoices[0]);
        int appointmentNum = options4.indexOf(appointmentChoice);
        Appointment oldAppointment = calendar.getAppointments().get(appointmentNum);

        oldAppointment.removeBooking(this);


        JOptionPane.showMessageDialog(null, "Choose the new appointment you wish to join: ",
                "Information", JOptionPane.INFORMATION_MESSAGE);

        // User chooses new appointment

        options = new ArrayList<>();
        incr1 = 1;
        for (Seller seller1 : sellers) {
            options.add("Seller #" + incr1 + ": " + seller1.getName());
            incr1++;
        }
        sellerChoices = new String[options.size()];
        sellerChoices = options.toArray(sellerChoices);
        sellerChoice = (String) JOptionPane.showInputDialog(null, "Choose the seller:",
                "Seller", JOptionPane.QUESTION_MESSAGE,
                null, sellerChoices, sellerChoices[0]);
        sellerNum = options.indexOf(sellerChoice);
        seller = sellers.get(sellerNum);

        options2 = new ArrayList<>();
        incr1 = 1;
        for (Store store1 : seller.getStores()) {
            options2.add("Store #" + incr1 + ": " + store1.getName());
            incr1++;
        }
        storeChoices = new String[options2.size()];
        storeChoices = options2.toArray(storeChoices);
        storeChoice = (String) JOptionPane.showInputDialog(null, "Choose the store:",
                "Store", JOptionPane.QUESTION_MESSAGE,
                null, storeChoices, storeChoices[0]);
        storeNum = options2.indexOf(storeChoice);
        store = seller.getStores().get(storeNum);

        options3 = new ArrayList<>();
        incr1 = 1;
        for (Cal calendar1 : store.getCalendars()) {
            options3.add("Calendar #" + incr1 + ": " + calendar1.getTitle());
            incr1++;
        }
        calendarChoices = new String[options3.size()];
        calendarChoices = options3.toArray(calendarChoices);
        calendarChoice = (String) JOptionPane.showInputDialog(null, "Choose the calendar:",
                "Calendar", JOptionPane.QUESTION_MESSAGE,
                null, calendarChoices, calendarChoices[0]);
        calendarNum = options3.indexOf(calendarChoice);
        calendar = store.getCalendars().get(calendarNum);

        options4 = new ArrayList<>();
        incr1 = 1;
        for (Appointment appt1 : calendar.getAppointments()) {
            options4.add("Appointment #" + incr1 + ": " + appt1.getAppointmentTitle());
            incr1++;
        }
        appointmentChoices = new String[options4.size()];
        appointmentChoices = options4.toArray(appointmentChoices);
        appointmentChoice = (String) JOptionPane.showInputDialog(null,
                "Choose the appointment:",
                "Appointment", JOptionPane.QUESTION_MESSAGE,
                null, appointmentChoices, appointmentChoices[0]);
        appointmentNum = options4.indexOf(appointmentChoice);
        Appointment newAppointment = calendar.getAppointments().get(appointmentNum);

        newAppointment.addBooking(this);

        JOptionPane.showMessageDialog(null, "Appointment rescheduled!",
                "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    // Export the data if wanted
    public synchronized void exportToCSV(String fileName) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            bw.write("Title,Description");
            for (Appointment appointment : approvedAppointments) {
                bw.newLine();
                bw.write(appointment.getAppointmentTitle() + "," + appointment.getMaxAttendees() + "," +
                        appointment.getApprovedBookings() +
                        "," + appointment.getStartTime() + "," + appointment.getEndTime() + "," +
                        appointment.getLastModified());
            }
            JOptionPane.showMessageDialog(null, "Calendars exported to CSV successfully",
                    "Successful export", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public synchronized void displayApprovedAppointments() {
        ArrayList<String> apdet = new ArrayList<String>();

        int incr = 1;
        for (Appointment apptdets : approvedAppointments) {
            apdet.add("Appointment " + incr + apptdets.toString());
            incr += 1;
        }

        JOptionPane.showMessageDialog(null, apdet, "Approved Appointment Details",
                JOptionPane.INFORMATION_MESSAGE);

    }

    public String getName() {
        return name;
    }

    public ArrayList<Appointment> getApprovedAppointments() {
        return approvedAppointments;
    }
}

