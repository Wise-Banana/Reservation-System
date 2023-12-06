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
        Scanner scanner = new Scanner(System.in);

        // Prints out the sellers and the stores

        ArrayList<String> sels = new ArrayList<String>();
        ArrayList<ArrayList<String>> listOfStores = new ArrayList<>();

        int incr1 = 1;
        for (Seller seller : sellers) {
            sels.add(incr1 + ": " + seller.getName());

            int incr2 = 1;
            ArrayList<String> temp = new ArrayList<String>();

            for (Store store : seller.getStores()) {
                temp.add(incr2 + ": " + store.getName());
                incr2 += 1;
            }
            listOfStores.set(incr1, temp);

            incr1 += 1;
        }

        String[] calsArray = sels.toArray(new String[0]);

        String chosenCal = (String) JOptionPane.showInputDialog(null,
                "Select the calendar you want", "Calendars",
                JOptionPane.PLAIN_MESSAGE, null, calsArray, null);

        int indexOfCal = sels.indexOf(chosenCal);
        ArrayList<String> chosenStore = listOfStores.get(indexOfCal);

        JOptionPane.showMessageDialog(null, chosenStore, "Store Details",
                JOptionPane.INFORMATION_MESSAGE);


// TODO
        String sellerNumber = JOptionPane.showInputDialog(null, "Choose a seller number", "Seller Selection",
                JOptionPane.QUESTION_MESSAGE);

        String storeNumber = JOptionPane.showInputDialog(null, "Choose a store number",
                "Store Selection", JOptionPane.QUESTION_MESSAGE);

        String[] storeNums = scanner.nextLine().split(",");

        Store actualStore = sellers.get(0).getStores().get(0);
        incr1 = 1;
        for (Seller seller : sellers) {
            int incr2 = 1;
            for (Store store : seller.getStores()) {
                if (Integer.parseInt(sellerNumber) == incr1 && Integer.parseInt(storeNumber) == incr2) {
                    actualStore = store;
                }
                incr2 += 1;
            }
            incr1 += 1;
        }

        String startTime = JOptionPane.showInputDialog(null, "Enter a start time", "Start Time Selection",
                JOptionPane.QUESTION_MESSAGE);

        String endTime = JOptionPane.showInputDialog(null, "Enter an end time", "End Time Selection",
                JOptionPane.QUESTION_MESSAGE);

        String date = JOptionPane.showInputDialog(null, "Enter the date", "Date Selection",
                JOptionPane.QUESTION_MESSAGE);

        incr1 = 1;
        ArrayList<Cal> cals;
        cals = actualStore.getCalendars();
        for (Cal cal : cals) {
            incr1 += 1;
            ArrayList<Appointment> appDetail = cal.getAppointments();
            for (Appointment appDeets : appDetail) {
                if (appDeets.isTimeSlotAvailable(startTime, endTime, date)) {
                    appDeets.addBooking(this);
                    cal.addAppointment(appDeets);
                    actualStore.addCustomer(this);
                }
            }
        }
        scanner.close();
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
            listOfStores.set(incr1, temp);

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

