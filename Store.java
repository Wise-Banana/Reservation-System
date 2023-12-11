import javax.swing.*;
import java.util.ArrayList;

/**
 * A class for the store class
 * <p>
 * Purdue University -- CS18000 -- Fall 2023 -- Project 05 --
 *
 * @author Monish Muralicharan, Viswanaath Jayasankar, Zehui Su,
 * Shreya Ramamurthy, Charlie Smith
 * @version Nov 13, 2023
 */

public class Store {
    private String name;
    private ArrayList<Cal> calendars;
    private ArrayList<Customer> customers;
    public ArrayList<Appointment> approvedAppointments = new ArrayList<>();
    public ArrayList<Appointment> unApprovedAppointments = new ArrayList<>();
    public ArrayList<Appointment> declinedAppointments = new ArrayList<>();

    public Store(String name) {
        this.name = name;
        this.calendars = new ArrayList<>();
        this.customers = new ArrayList<>();

    }

    public void addCalendar(Cal calendar) {
        calendars.add(calendar);
    }

    public ArrayList<Cal> getCalendars() {
        return calendars;
    }

    public ArrayList<Appointment> getUnApprovedAppointments() {
        return unApprovedAppointments;
    }

    public ArrayList<Appointment> getApprovedAppointments() {
        return approvedAppointments;
    }

    public void approveAppointment(Appointment app) {
        this.unApprovedAppointments.remove(app);
        this.approvedAppointments.add(app);
    }

    public void declineAppointment(Appointment app) {
        this.unApprovedAppointments.remove(app);
        this.declinedAppointments.add(app);
    }

    public void deleteCalendar(Cal calendar) {
        boolean temp = false;
        for (Cal calendar1 : calendars) {
            if (calendar1.getTitle().equals(calendar.getTitle())) {
                calendars.remove(calendar);
                JOptionPane.showMessageDialog(null, "Calendar deleted successfully!");
                temp = true;
                break;
            }
        }
        if (!temp) {
            JOptionPane.showMessageDialog(null,
                    "Invalid Calendar entered. Calendar not deleted. Please try again.");
        }
    }

    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public String getName() {
        return name;
    }

    //Display the appointments
    public synchronized void displayAppointments() {
        ArrayList<String> cals = new ArrayList<String>();
        ArrayList<ArrayList<String>> listOfApps = new ArrayList<>();

        int incr1 = 1;
        for (Cal calendar : this.calendars) {
            cals.add(incr1 + ": " + calendar.getTitle());

            int incr2 = 1;
            ArrayList<String> temp = new ArrayList<String>();

            for (Appointment apptdets : calendar.getAppointments()) {
                temp.add(incr2 + ": " + apptdets.getAppointmentTitle() + "\n" + apptdets.showDetails());
                incr2 += 1;
            }
            listOfApps.add(temp);

            incr1 += 1;
        }

        String[] calsArray = cals.toArray(new String[0]);

        String chosenCal = (String) JOptionPane.showInputDialog(null,
                "Select the calendar you want", "Calendars",
                JOptionPane.PLAIN_MESSAGE, null, calsArray, null);

        int indexOfCal = cals.indexOf(chosenCal);
        ArrayList<String> chosenApp = listOfApps.get(indexOfCal);

        JOptionPane.showMessageDialog(null, chosenApp, "Appointment Details",
                JOptionPane.INFORMATION_MESSAGE);


    }
}
