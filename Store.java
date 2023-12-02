import java.util.ArrayList;

/**
 * A class for the store class
 *
 * Purdue University -- CS18000 -- Fall 2023 -- Project 04 --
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
    public void deleteCalendar(Cal calendar) {
        for (Cal calendar1 : calendars) {
            if (calendar1 == calendar) {
                calendars.remove(calendar);
            }
        }
    }

    public ArrayList<Customer> getCustomers(){
        return customers;
    }

    public void addCustomer(Customer customer){
        customers.add(customer);
    }

    public String getName() {
        return name;
    }

    //Display the appointments
    public synchronized void displayAppointments(){
        int incr1 = 1;
        for (Cal calendar : this.calendars){
            System.out.println("This is calendar #" + incr1 + ": " + calendar.getTitle());
            int incr2 = 1;
            for (Appointment apptdets : calendar.getAppointments()){
                System.out.println("This is appointment #" + incr2 + ": " + apptdets.getAppointmentTitle());
                System.out.println(apptdets.showDetails());
                incr2 += 1;
            }
            incr1 += 1;
        }
    }
}
