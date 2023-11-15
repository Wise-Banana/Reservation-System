import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * A class for the seller extending User
 *
 * Purdue University -- CS18000 -- Fall 2023 -- Project 04 --
 *
 * @author Monish Muralicharan, Viswanaath Jayasankar, Zehui Su,
 * Shreya Ramamurthy, Charlie Smith
 * @version Nov 13, 2023
 */

public class Seller extends User {
    private static final String IMPORT_MSG = "Do you want to import the file? (Y/N)";

    private String name;
    private ArrayList<Store> stores;

    public Seller(String username, String password, String name) {
        super(username, password, "Seller");
        this.name = name;
        this.stores = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<Store> getStores(){
        return stores;
    }

    public void addStore(Store store){
        stores.add(store);
    }

    // Reschedule for sellers
    public void reschedule(ArrayList<Customer> customers, ArrayList<Seller> sellers){
        Scanner scanner = new Scanner(System.in);
        int incr1 = 1;
        int incr2 = 1;
        for (Store store : stores){
            System.out.println("This is store #" + incr2 + ": " + store.getName());
            incr2 += 1;
        }

        System.out.println("Which store? Choose the store number separated by a comma: (EX: 1,1 or 1,2)");
        int storeNum = Integer.parseInt(scanner.nextLine());

        Store actualStore = stores.get(storeNum);

        incr1 = 1;
        for (Customer customer : customers){
            System.out.println("This is customer #" + incr1 + ": " + customer.getName());
        }
        System.out.println("Choose the customer number: ");
        int customerNum = Integer.parseInt(scanner.nextLine());
        Customer actualCustomer = customers.get(customerNum-1);

        incr1 = 1;
        for (AppointmentDetails apptdets : actualCustomer.getApprovedAppointments()){
            System.out.println("This is appointment #" + incr1 + ": \n" + apptdets.showDetails());
            incr1 += 1;
        }
        System.out.println("Choose the appointment number to move: ");
        int appointmentNum = Integer.parseInt(scanner.nextLine());
        AppointmentDetails actualAppointment = actualCustomer.getApprovedAppointments().get(appointmentNum-1);
        actualCustomer.cancelAppointment(actualAppointment, sellers);

        System.out.println("Choose the new appointment");
        System.out.println("Enter a start time.");
        String startTime = scanner.nextLine();
        System.out.println("Enter a end time.");
        String endTime = scanner.nextLine();

        System.out.println("Enter the date");
        String date = scanner.nextLine();

        ArrayList<Calendar> cals;
        cals = actualStore.getCalendars();
        for (Calendar cal : cals) {
            ArrayList<AppointmentDetails> appDetail = cal.getAppointments();
            for (AppointmentDetails appDeets: appDetail) {
                if (appDeets.isTimeSlotAvailable(startTime, endTime, date)){
                    actualCustomer.addAppointment(appDeets);
                    appDeets.addBooking(actualCustomer);
                    cal.addAppointment(appDeets);
                }
            }
        }

        System.out.println("Customer switched to new appointment!");
        scanner.close();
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

            System.out.println("Calendars imported from CSV successfully.");
        } catch (IOException e) {
            //e.printStackTrace();
            System.out.println("Failed to read file");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            Seller seller = new Seller("username", "password", "Alexander Hamilton");
            System.out.println(IMPORT_MSG);
            String importFile = scanner.nextLine();
            if (importFile.equals("Y")) {
                System.out.println("Please enter the file path: ");
                String filePath = scanner.nextLine();
                seller.importFile(filePath);
            } else if (importFile.equals("N")) {
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }

    // Confirm the appointment
    public void confirmAppointment(AppointmentDetails appointment) {
        Scanner s = new Scanner(System.in);
        System.out.println(appointment.showDetails());
        System.out.println("Do you approve this appointment? Yes or No");
        String response = s.nextLine();
        while(!((response.equalsIgnoreCase("Yes")) || (response.equalsIgnoreCase("No")))){
            System.out.println("Invalid Response. Please enter either yes or no. Do you approve this appointment?:");
            response = s.nextLine();
        }

        if (response.equalsIgnoreCase("Yes")){
            unApprovedAppointments.remove(appointment);
            approvedAppointments.add(appointment);
            System.out.println("Appointment approved successfully!");
        } else {
            unApprovedAppointments.remove(appointment);
            declinedAppointments.add(appointment);
            System.out.println("Appointment declined successfully!");
        }
        s.close();
    }


    public void viewApprovedAppointmentsByStore() {
        for (Store store : stores) {
            System.out.println("Store: " + store.getName());
            for (Calendar calendar : store.getCalendars()) {
                for (AppointmentDetails appointment : calendar.getAppointments()) {
                    if (approvedAppointments.contains(appointment)) {
                        System.out.println(appointment.showDetails());
                    }
                }
            }
        }
    }
    
    public void createCalendar(Store store, String title, String description) {
        boolean temp = false;
        for (Store store1 : stores) {
            if (store1 == store) {
                Calendar newCalendar = new Calendar(title, description);
                store1.addCalendar(newCalendar);
                System.out.println("Calendar created successfully!");
                temp = true;
            }
        }
        if (!temp) {
            System.out.println("Invalid Store entered. Calendar not created. PLease try again.");
        }
    }

    public void editCalendar(Calendar calendar, String newTitle, String newDescription) {
        boolean temp = false;

        for (Store store : stores) {
            for (Calendar calendar1 : store.getCalendars()) {
                if (calendar1 == calendar) {
                    calendar.setTitle(newTitle);
                    calendar.setDescription(newDescription);
                    System.out.println("Calendar edited successfully!");
                    temp = true;
                }
            }
        }
        if (!temp) {
            System.out.println("Invalid Calendar entered. Calendar not changed. Please try again.");
        }
    }

    public void deleteCalendar(Calendar calendar) {
        boolean temp = false;

        for (Store store : stores) {
            for (Calendar calendar1 : store.getCalendars()) {
                if (calendar1 == calendar) {
                    store.deleteCalendar(calendar);
                    System.out.println("Calendar deleted successfully!");
                    temp = true;
                }
            }
        }
        if (!temp) {
            System.out.println("Invalid Calendar entered. Calendar not deleted. PLease try again.");
        }
    }
    
    public Calendar[] getCalendars() {
        ArrayList<Calendar> calList = new ArrayList<>();
        for (Store store : stores) {
            ArrayList<Calendar> temp = store.getCalendars();
            for (Calendar cal : temp){
                calList.add(cal);
            }
        }
        return (calList.toArray(new Calendar[0]));
    }
}



