import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.channels.CancelledKeyException;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * A class for the seller extending User
 * <p>
 * Purdue University -- CS18000 -- Fall 2023 -- Project 05 --
 *
 * @author Monish Muralicharan, Viswanaath Jayasankar, Zehui Su,
 * Shreya Ramamurthy, Charlie Smith
 * @version Nov 13, 2023
 */

public class Seller {
    private static final String IMPORT_MSG = "Do you want to import the file? (Y/N)";
    private static final String STORE_MSG =
            "Which store? Choose the store number separated by a comma: (EX: 1,1 or 1,2)";

    private static final String CUSTOMER_MSG = "Choose the customer number: ";
    private static final String INVALID_MSG =
            "Invalid Response. Please enter either yes or no. Do you approve this appointment?:";
    public static final String APT_MSG = "Choose the appointment number to move: ";
    private String name;
    private String username;
    private String password;
    private String role;
    private ArrayList<Store> stores;
    private ArrayList<Appointment> unApprovedAppointments;
    private ArrayList<Appointment> approvedAppointments;

    public Seller(String username, String password, String name) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.stores = new ArrayList<>();
    }

    public String getName() {
        return name;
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

    public void setPassword(String password) {
        this.password = password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public ArrayList<Store> getStores() {
        return stores;
    }

    public void addStore(Store store) {
        stores.add(store);
    }

    // Reschedule for sellers
    public void reschedule(ArrayList<Customer> customers, ArrayList<Seller> sellers) {

        // User chooses old appointment
        ArrayList<String> options2 = new ArrayList<>();
        int incr1 = 1;
        for (Store store : this.getStores()) {
            options2.add("Store #" + incr1 + ": " + store.getName());
            incr1++;
        }
        String[] storeChoices = new String[options2.size()];
        storeChoices = options2.toArray(storeChoices);
        String storeChoice = (String) JOptionPane.showInputDialog(null, "Choose the store:",
                "Store", JOptionPane.QUESTION_MESSAGE,
                null, storeChoices, storeChoices[0]);
        int storeNum = options2.indexOf(storeChoice);
        Store store = this.getStores().get(storeNum);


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
                "Choose the appointment you wish to move the customer from:",
                "Appointment", JOptionPane.QUESTION_MESSAGE,
                null, appointmentChoices, appointmentChoices[0]);
        int appointmentNum = options4.indexOf(appointmentChoice);
        Appointment oldAppointment = calendar.getAppointments().get(appointmentNum);


        ArrayList<String> options5 = new ArrayList<>();
        incr1 = 1;
        for (Customer c : customers) {
            options5.add("Customer #" + incr1 + ": " + c.getUsername());
            incr1++;
            break;
        }
        String[] customerChoices = new String[options5.size()];
        customerChoices = options5.toArray(customerChoices);
        String customerChoice = (String) JOptionPane.showInputDialog(null,
                "Choose the customer:",
                "Customer", JOptionPane.QUESTION_MESSAGE,
                null, customerChoices, customerChoices[0]);
        int customerNum = options5.indexOf(customerChoice);
        Customer customer = customers.get(customerNum);

        // User chooses new appointment

        options3 = new ArrayList<>();
        incr1 = 1;
        for (Cal calendar1 : store.getCalendars()) {
            options3.add("Calendar #" + incr1 + ": " + calendar1.getTitle());
            incr1++;
        }
        calendarChoices = new String[options3.size()];
        calendarChoices = options3.toArray(calendarChoices);
        calendarChoice = (String) JOptionPane.showInputDialog(null, "Choose the new calendar:",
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
                "Choose the appointment to move the customer to:",
                "Appointment", JOptionPane.QUESTION_MESSAGE,
                null, appointmentChoices, appointmentChoices[0]);
        appointmentNum = options4.indexOf(appointmentChoice);
        Appointment newAppointment = calendar.getAppointments().get(appointmentNum);

        JOptionPane.showMessageDialog(null, "Customer rescheduled!",
                "Success", JOptionPane.INFORMATION_MESSAGE);

        //_____________________________________//
        /*
        int incr1 = 1;
        int incr2 = 1;
        for (Store store : stores) {
            JOptionPane.showMessageDialog(null, "This is store #" + incr2 + ": " + store.getName());
            incr2 += 1;
        }

        String storeNumStr = JOptionPane.showInputDialog(null, STORE_MSG);
        int storeNum = Integer.parseInt(storeNumStr);
        Store actualStore = stores.get(storeNum);

        incr1 = 1;
        for (Customer customer : customers) {
            JOptionPane.showMessageDialog(null, "This is customer #" + incr1 + ": " + customer.getName());
        }
        JOptionPane.showMessageDialog(null, "Choose the customer number: ");
        String customerNumStr = JOptionPane.showInputDialog(null, CUSTOMER_MSG);
        int customerNum = Integer.parseInt(customerNumStr);
        Customer actualCustomer = customers.get(customerNum - 1);

        incr1 = 1;
        for (Appointment apptdets : actualCustomer.getApprovedAppointments()) {
            JOptionPane.showMessageDialog(null, "This is appointment #" + incr1 + ": \n" +
            apptdets.showDetails() + "\n");
            incr1 += 1;
        }

        String appointmentNumStr = JOptionPane.showInputDialog(null, APT_MSG);
        int appointmentNum = Integer.parseInt(appointmentNumStr);
        Appointment actualAppointment = actualCustomer.getApprovedAppointments().get(appointmentNum - 1);
        actualCustomer.cancelSpecificAppointment(actualAppointment, sellers);

        JOptionPane.showMessageDialog(null, "Choose the new appointment");
        String startTime = JOptionPane.showInputDialog(null, "Enter a start time.");
        String endTime = JOptionPane.showInputDialog(null, "Enter a end time.");
        String date = JOptionPane.showInputDialog(null, "Enter the date");

        ArrayList<Cal> cals;
        cals = actualStore.getCalendars();
        for (Cal calendar : cals) {
            ArrayList<Appointment> appDetail = calendar.getAppointments();
            for (Appointment appDeets : appDetail) {
                if (appDeets.isTimeSlotAvailable(startTime, endTime, date)) {
                    actualCustomer.addAppointment(appDeets);
                    appDeets.addBooking(actualCustomer);
                    calendar.addAppointment(appDeets);
                }
            }
        }

        JOptionPane.showMessageDialog(null, "Customer switched to new appointment!");*/
    }

    // Import the file if needed
    public void importFile(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            String title = br.readLine();
            String description = br.readLine();
            Cal calendar = new Cal(title, description);

            while ((line = br.readLine()) != null) {
                String[] details = line.split(",");
                //split the details
                String appointmentTitle = details[0].trim();
                String maxAttendees = details[1].trim();
                String date = details[2].trim();
                String startTime = details[3].trim();
                String endTime = details[4].trim();
                Appointment appointment = new Appointment(appointmentTitle, maxAttendees, date, startTime, endTime);
                calendar.addAppointment(appointment);
            }

            JOptionPane.showMessageDialog(null, "Calendars imported from CSV successfully.");
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "No existing file.");
        } catch (ArrayIndexOutOfBoundsException e) {
            JOptionPane.showMessageDialog(null, "Index out of bound.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading file.");
        }
    }

    public static void main(String[] args) {
        try {
            Seller seller = new Seller("username", "password", "Alexander Hamilton");
            String importFile = JOptionPane.showInputDialog(null, IMPORT_MSG);
            if (importFile.equals("Y")) {
                String filePath = JOptionPane.showInputDialog(null,
                        "Please enter the file path: ");
                seller.importFile(filePath);
            } else if (importFile.equals("N")) {
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {

        }
    }

    // Confirm the appointment
    public void confirmAppointment(Appointment appointment) {
        JOptionPane.showMessageDialog(null, appointment.showDetails());
        String response = JOptionPane.showInputDialog(null,
                "Do you approve this appointment? Yes or No");

        while (!((response.equalsIgnoreCase("Yes")) || (response.equalsIgnoreCase("No")))) {
            response = JOptionPane.showInputDialog(null, INVALID_MSG);
        }

        if (response.equalsIgnoreCase("Yes")) {
            unApprovedAppointments.remove(appointment);
            approvedAppointments.add(appointment);
            System.out.println("Appointment approved successfully!");
        } else {
            unApprovedAppointments.remove(appointment);
            System.out.println("Appointment declined successfully!");
        }
    }


    public void viewApprovedAppointmentsByStore() {
        for (Store store : stores) {
            JOptionPane.showMessageDialog(null, "Store: " + store.getName());
            for (Cal calendar : store.getCalendars()) {
                for (Appointment appointment : calendar.getAppointments()) {
                    if (approvedAppointments.contains(appointment)) {
                        JOptionPane.showMessageDialog(null, appointment.showDetails());
                    }
                }
            }
        }
    }

    public void createCalendar(Store store, String title, String description) {
        boolean temp = false;
        for (Store store1 : stores) {
            if (store1.equals(store)) {
                Cal newCalendar = new Cal(title, description);
                store1.addCalendar(newCalendar);
                JOptionPane.showMessageDialog(null, "Calendar created successfully!");
                temp = true;
            }
        }
        if (!temp) {
            JOptionPane.showMessageDialog(null,
                    "Invalid Store entered. Calendar not created. PLease try again.");
        }
    }

    public void editCalendar(Cal calendar, String newTitle, String newDescription) {
        boolean temp = false;

        for (Store store : stores) {
            for (Cal calendar1 : store.getCalendars()) {
                if (calendar1 == calendar) {
                    calendar.setTitle(newTitle);
                    calendar.setDescription(newDescription);
                    JOptionPane.showMessageDialog(null, "Calendar edited successfully!");
                    temp = true;
                }
            }
        }
        if (!temp) {
            JOptionPane.showMessageDialog(null,
                    "Invalid Calendar entered. Calendar not changed. Please try again.");
        }
    }

    public void deleteCalendar(Store store, Cal calendar) {
        store.deleteCalendar(calendar);
    }

    public Cal[] getCalendars() {
        ArrayList<Cal> calList = new ArrayList<>();
        for (Store store : stores) {
            ArrayList<Cal> temp = store.getCalendars();
            for (Cal cal : temp) {
                calList.add(cal);
            }
        }
        return (calList.toArray(new Cal[0]));
    }
}






