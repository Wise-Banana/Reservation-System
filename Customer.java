import java.io.*;
import java.lang.reflect.Array;
import java.util.*;
import java.util.Scanner;

/**
 * A class for customer extending User
 *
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

    public String getRole(){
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

    public void addAppointment(Appointment appointment){
        approvedAppointments.add(appointment);
    }

    public void addUnapprovedAppointment(Appointment appointment){
        unApprovedAppointments.add(appointment);
    }

    // Make the appointments
    public synchronized void makeAppointment(ArrayList<Seller> sellers) {
        Scanner scanner = new Scanner(System.in);

        // Prints out the sellers and the stores
        int incr1 = 1;
        for (Seller seller : sellers){
            System.out.println("This is seller #" + incr1 + ": " + seller.getName());
            int incr2 = 1;
            for (Store store : seller.getStores()){
                System.out.println("This is store #" + incr2 + ": " + store.getName());
                incr2 += 1;
            }
            incr1 += 1;
        }

        System.out.println("Which store? Choose the seller number and store number separated by a comma: (EX: 1,1 or 1,2)");
        String[] storeNums = scanner.nextLine().split(",");

        Store actualStore = sellers.get(0).getStores().get(0);
        incr1 = 1;
        for (Seller seller : sellers){
            int incr2 = 1;
            for (Store store : seller.getStores()){
                if (Integer.parseInt(storeNums[0]) == incr1 && Integer.parseInt(storeNums[1]) == incr2){
                    actualStore = store;
                }
                incr2 += 1;
            }
            incr1 += 1;
        }
        System.out.println("Enter a start time.");
        String startTime = scanner.nextLine();
        System.out.println("Enter a end time.");
        String endTime = scanner.nextLine();

        System.out.println("Enter the date");
        String date = scanner.nextLine();

        incr1 = 1;
        ArrayList<Cal> cals;
        cals = actualStore.getCalendars();
        for (Cal cal : cals) {
            incr1 += 1;
            ArrayList<Appointment> appDetail = cal.getAppointments();
            for (Appointment appDeets: appDetail) {
                if (appDeets.isTimeSlotAvailable(startTime, endTime, date)){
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
        for (Appointment appt : approvedAppointments){
            if (appt.equals(appointment)){
                approvedAppointments.remove(appointment);
            }
        }
        for (Appointment appt : unApprovedAppointments){
            if (appt.equals(appointment)){
                unApprovedAppointments.remove(appointment);
            }
        }
        for (Seller seller : sellers){
            for (Store store : seller.getStores()){
                for (Cal calendar : store.getCalendars()){
                    for (Appointment appt : calendar.getAppointments()){
                        if (appt.equals(appointment)){
                            calendar.removeApprovedAppointment(appointment);
                        }
                    }
                }
            }
        }
    }

    // Reschedule the appointments
    public synchronized void reschedule(ArrayList<Seller> sellers){
        // Add the sellers arraylist to the menu
        Scanner scanner = new Scanner(System.in);
        int incr1 = 1;
        for (Seller seller : sellers){
            System.out.println("This is seller #" + incr1 + ": " + seller.getName());
            int incr2 = 1;
            for (Store store : seller.getStores()){
                System.out.println("This is store #" + incr2 + ": " + store.getName());
                incr2 += 1;
            }
            incr1 += 1;
        }

        System.out.println("Which store? Choose the seller number and store number separated by a comma: (EX: 1,1 or 1,2)");
        String[] storeNums = scanner.nextLine().split(",");

        Store actualStore = sellers.get(0).getStores().get(0);
        incr1 = 1;
        for (Seller seller : sellers){
            int incr2 = 1;
            for (Store store : seller.getStores()){
                if (Integer.parseInt(storeNums[0]) == incr1 && Integer.parseInt(storeNums[1]) == incr2){
                    actualStore = store;
                }
                incr2 += 1;
            }
            incr1 += 1;
        }
        

        incr1 = 1;
        for (Appointment apptdets : approvedAppointments){
            System.out.println("This is approved appointment #" + incr1 + ": " + apptdets.getAppointmentTitle());
            incr1 += 1;
        }
        System.out.println("Choose which appointment to move by typing the appointment number");
        int appointmentNum = scanner.nextInt();
        scanner.nextLine();

        approvedAppointments.remove(appointmentNum-1);

        actualStore.displayAppointments();
        System.out.println("Choose the calendar number and appointment number separated by a comma for the new appointment. (EX: 1,1 or 2,3)");
        String newApptNums = scanner.nextLine();
        Appointment appointment = actualStore.getCalendars().get(Integer.parseInt(newApptNums.substring(0,1))-1).getAppointments().get(Integer.parseInt(newApptNums.substring(2,3))-1);
        appointment.addBooking(this);
        unApprovedAppointments.add(appointment);

        System.out.println("Switched to new appointment!");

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
            System.out.println("Calendars exported to CSV successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public synchronized void displayApprovedAppointments(){
        int incr = 1;
        for (Appointment apptdets : approvedAppointments) {
            System.out.println("Appointment " + incr);
            System.out.println(apptdets.toString());
            incr += 1;
        }
    }

    public String getName() {
        return name;
    }

    public ArrayList<Appointment> getApprovedAppointments() {
        return approvedAppointments;
    }
}

