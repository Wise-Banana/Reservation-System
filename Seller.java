import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * A class for the seller extending User
 * <p>
 * Purdue University -- CS18000 -- Fall 2023 -- Project 04 --
 *
 * @author Monish Muralicharan, Viswanaath Jayasankar, Zehui Su,
 * Shreya Ramamurthy, Charlie Smith
 * @version Nov 13, 2023
 */

public class Seller {
    private static final String IMPORT_MSG = "Do you want to import the file? (Y/N)";
    private static final String STORE_MSG = "Which store? Choose the store number separated by a comma: (EX: 1,1 or 1,2)";

    private static final String CUSTOMER_MSG = "Choose the customer number: ";
    private static final String INVALID_MSG = "Invalid Response. Please enter either yes or no. Do you approve this appointment?:";
    public static final String APT_MSG = "Choose the appointment number to move: ";
    private String name;
    private String username;
    private String password;
    private String role;
    private ArrayList<Store> stores;

    public Seller(String username, String password, String name) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.stores = new ArrayList<>();
    }

    public String getName() {
        return name;
    }
    public String getRole(){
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
        for (AppointmentDetails apptdets : actualCustomer.getApprovedAppointments()) {
            JOptionPane.showMessageDialog(null, "This is appointment #" + incr1 + ": \n" + apptdets.showDetails());
            incr1 += 1;
        }
        
        String appointmentNumStr = JOptionPane.showInputDialog(null, APT_MSG);
        int appointmentNum = Integer.parseInt(appointmentNumStr);
        AppointmentDetails actualAppointment = actualCustomer.getApprovedAppointments().get(appointmentNum - 1);
        actualCustomer.cancelAppointment(actualAppointment, sellers);

        JOptionPane.showMessageDialog(null, "Choose the new appointment");
        String startTime = JOptionPane.showInputDialog(null, "Enter a start time.");
        String endTime = JOptionPane.showInputDialog(null, "Enter a end time.");
        String date = JOptionPane.showInputDialog(null, "Enter the date");

        ArrayList<Calendar> cals;
        cals = actualStore.getCalendars();
        for (Calendar cal : cals) {
            ArrayList<AppointmentDetails> appDetail = cal.getAppointments();
            for (AppointmentDetails appDeets : appDetail) {
                if (appDeets.isTimeSlotAvailable(startTime, endTime, date)) {
                    actualCustomer.addAppointment(appDeets);
                    appDeets.addBooking(actualCustomer);
                    cal.addAppointment(appDeets);
                }
            }
        }

        JOptionPane.showMessageDialog(null, "Customer switched to new appointment!");
    }

    // Import the file if needed
    public void importFile(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            String title = br.readLine();
            String description = br.readLine();
            Calendar calendar = new Calendar(title, description);

            while ((line = br.readLine()) != null) {
                String[] details = line.split(",");
                //split the details
                String appointmentTitle = details[0].trim();
                String maxAttendees = details[1].trim();
                String date = details[2].trim();
                String startTime = details[3].trim();
                String endTime = details[4].trim();
                AppointmentDetails appointment = new AppointmentDetails(appointmentTitle, maxAttendees, date, startTime, endTime);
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
                String filePath = JOptionPane.showInputDialog(null, "Please enter the file path: ");
                seller.importFile(filePath);
            } else if (importFile.equals("N")) {
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {

        }
    }

    // Confirm the appointment
    public void confirmAppointment(AppointmentDetails appointment) {
        JOptionPane.showMessageDialog(null, appointment.showDetails());
        String response = JOptionPane.showInputDialog(null, "Do you approve this appointment? Yes or No");

        while (!((response.equalsIgnoreCase("Yes")) || (response.equalsIgnoreCase("No")))) {
            response = JOptionPane.showInputDialog(null, INVALID_MSG);
        }

        if (response.equalsIgnoreCase("Yes")) {
            unApprovedAppointments.remove(appointment);
            approvedAppointments.add(appointment);
            System.out.println("Appointment approved successfully!");
        } else {
            unApprovedAppointments.remove(appointment);
            declinedAppointments.add(appointment);
            System.out.println("Appointment declined successfully!");
        }
    }


    public void viewApprovedAppointmentsByStore() {
        for (Store store : stores) {
            JOptionPane.showMessageDialog(null, "Store: " + store.getName());
            for (Calendar calendar : store.getCalendars()) {
                for (AppointmentDetails appointment : calendar.getAppointments()) {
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
                Calendar newCalendar = new Calendar(title, description);
                store1.addCalendar(newCalendar);
                JOptionPane.showMessageDialog(null, "Calendar created successfully!");
                temp = true;
            }
        }
        if (!temp) {
            JOptionPane.showMessageDialog(null, "Invalid Store entered. Calendar not created. PLease try again.");
        }
    }

    public void editCalendar(Calendar calendar, String newTitle, String newDescription) {
        boolean temp = false;

        for (Store store : stores) {
            for (Calendar calendar1 : store.getCalendars()) {
                if (calendar1 == calendar) {
                    calendar.setTitle(newTitle);
                    calendar.setDescription(newDescription);
                    JOptionPane.showMessageDialog(null, "Calendar edited successfully!");
                    temp = true;
                }
            }
        }
        if (!temp) {
            JOptionPane.showMessageDialog(null, "Invalid Calendar entered. Calendar not changed. Please try again.");
        }
    }

    public void deleteCalendar(Calendar calendar) {
        boolean temp = false;

        for (Store store : stores) {
            for (Calendar calendar1 : store.getCalendars()) {
                if (calendar1 == calendar) {
                    store.deleteCalendar(calendar);
                    JOptionPane.showMessageDialog(null, "Calendar deleted successfully!");
                    temp = true;
                }
            }
        }
        if (!temp) {
            JOptionPane.showMessageDialog(null, "Invalid Calendar entered. Calendar not deleted. PLease try again.");
        }
    }

    public Calendar[] getCalendars() {
        ArrayList<Calendar> calList = new ArrayList<>();
        for (Store store : stores) {
            ArrayList<Calendar> temp = store.getCalendars();
            for (Calendar cal : temp) {
                calList.add(cal);
            }
        }
        return (calList.toArray(new Calendar[0]));
    }
}






