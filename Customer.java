import javax.swing.*;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;
import java.util.Scanner;

/**
 * A class for customer extending User
 * <p>
 * Purdue University -- CS18000 -- Fall 2023 -- Project 04 --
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
        String calendarChoice = (String) JOptionPane.showInputDialog(null, "Choose the calendar:",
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
        String appointmentChoice = (String) JOptionPane.showInputDialog(null, "Choose the appointment:",
                "Calendar", JOptionPane.QUESTION_MESSAGE,
                null, appointmentChoices, appointmentChoices[0]);
        int appointmentNum = options4.indexOf(appointmentChoice);
        Appointment appointment = calendar.getAppointments().get(appointmentNum);

        appointment.addBooking(this);

        JOptionPane.showMessageDialog(null, "Successfully made appointment", "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // Cancel the appointments
    public void cancelAppointment(Appointment appointment, ArrayList<Seller> sellers) {
        for (Appointment appt : approvedAppointments) {
            if (appt.equals(appointment)) {
                approvedAppointments.remove(appointment);
            }
        }
        for (Appointment appt : unApprovedAppointments) {
            if (appt.equals(appointment)) {
                unApprovedAppointments.remove(appointment);
            }
        }
        for (Seller seller : sellers) {
            for (Store store : seller.getStores()) {
                for (Cal calendar : store.getCalendars()) {
                    for (Appointment appt : calendar.getAppointments()) {
                        if (appt.equals(appointment)) {
                            calendar.removeApprovedAppointment(appointment);
                        }
                    }
                }
            }
        }
    }

    // Reschedule the appointments
    public synchronized void reschedule(ArrayList<Seller> sellers) {
        // Add the sellers arraylist to the menu

        ArrayList<String> sels = new ArrayList<String>();
        ArrayList<ArrayList<String>> listOfStores = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);
        int incr1 = 1;
        for (Seller seller : sellers) {
            sels.add("This is seller #" + incr1 + ": " + seller.getName());

            int incr2 = 1;
            ArrayList<String> temp = new ArrayList<String>();

            for (Store store : seller.getStores()) {
                temp.add("This is store #" + incr2 + ": " + store.getName());
                incr2 += 1;
            }
            listOfStores.add(temp);
            incr1 += 1;
        }

        int selNum = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter the Seller number for the new " +
                "appointment", "Seller Number Selection", JOptionPane.QUESTION_MESSAGE));
        int storeNum = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter the Store number for the new " +
                "appointment", "Store Number Selection", JOptionPane.QUESTION_MESSAGE));

        Store actualStore = sellers.get(0).getStores().get(0);
        incr1 = 1;
        for (Seller seller : sellers) {
            int incr2 = 1;
            for (Store store : seller.getStores()) {
                if (selNum == incr1 && storeNum == incr2) {
                    actualStore = store;
                }
                incr2 += 1;
            }
            incr1 += 1;
        }


        ArrayList<String> approvedApps = new ArrayList<String>();

        incr1 = 1;
        for (Appointment apptdets : approvedAppointments) {
            approvedApps.add("This is approved appointment #" + incr1 + ": " + apptdets.getAppointmentTitle());
            incr1 += 1;
        }

        JOptionPane.showMessageDialog(null, approvedApps, "Approved Appointments",
                JOptionPane.INFORMATION_MESSAGE);

        int oldAppNum = Integer.parseInt(JOptionPane.showInputDialog(null, "Choose which appointment to move by typing the appointment number",
                "Old Appointment Number Selection", JOptionPane.QUESTION_MESSAGE));

        approvedAppointments.remove(oldAppNum - 1);

        actualStore.displayAppointments();
        int calNum = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter the calendar number for the new " +
                "appointment", "Calendar Number", JOptionPane.QUESTION_MESSAGE));
        int appNum = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter the appointment number for the new " +
                "appointment", "Appointment Number", JOptionPane.QUESTION_MESSAGE));

        Appointment appointment = actualStore.getCalendars().get(calNum).getAppointments().get(appNum);
        appointment.addBooking(this);
        unApprovedAppointments.add(appointment);

        JOptionPane.showMessageDialog(null, "Switched to new appointment!",
                "Successful rescheduling", JOptionPane.INFORMATION_MESSAGE);

        scanner.close();
    }

    // Export the data if wanted
    public synchronized void exportToCSV(String fileName) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            bw.write("Title,Description");
            for (Appointment appointment : approvedAppointments) {
                bw.newLine();
                bw.write(appointment.getAppointmentTitle() + "," + appointment.getMaxAttendees() + "," + appointment.getApprovedBookings() +
                        "," + appointment.getStartTime() + "," + appointment.getEndTime() + "," + appointment.getLastModified());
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

