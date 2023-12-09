import java.io.*;
import java.lang.reflect.Array;
import java.net.ConnectException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.*;





/**
 * A class for the menu selection
 * <p>
 * Purdue University -- CS18000 -- Fall 2023 -- Project 04 --
 *
 * @author Monish Muralicharan, Viswanaath Jayasankar, Zehui Su,
 * Shreya Ramamurthy, Charlie Smith
 * @version Nov 13, 2023
 */

public class Menu extends Thread {

    // To make the main method synchronized
    private static Object checker = new Object();

    private String roleTemp;

    private final Socket clientSocket;

    // Static Strings

    private static final String USER_FILE = "User.csv";
    private static final String THANKS_MSG = "Thank you for using our system!";
    private static final String INVALID_MSG = "Please type a valid answer!";
    private static final String WELCOME_MSG = "Welcome to the Reservation System!";
    private static final String HAVE_ACCOUNT_MSG = "Do you have an account? (Y/N)";
    private static final String CREATE_ACCOUNT_MSG = "Do you want to create an account? (Y/N)";
    private static final String USERNAME_MSG = "Please enter your username: ";
    private static final String PASSWORD_MSG = "Please enter your password: ";
    private static final String ROLE_MSG = "Please enter your role(Seller/Customer) ";
    private static final String EXIST_MSG = "The username already exists!";
    private static final String WRONG_MSG = "Your password is wrong!";
    private static final String FOUND_MSG = "Username not found!";
    private static final String SUCCESS_MSG = "Log in successfully!";
    private static final String SELLER_MSG = "Welcome to the Seller System!";
    private static final String SORT_MSG = "Do you want to sort the dashboard?";
    private static final String CUSTOMER_MSG = "Welcome to the Customer System!";
    private static final String EXIT_MSG = "Do you want to log out now? (Y/N)";

    private static ArrayList<Customer> customers = new ArrayList<>();
    private static ArrayList<Seller> sellers = new ArrayList<>();
    private Customer customer;
    private Seller seller;

    public Menu (Socket socket){
        this.clientSocket = socket;
    }

    // Write files for sellers and customers
    public synchronized void writeFiles() {
        try {
            BufferedWriter bwUser = new BufferedWriter(new FileWriter("User.csv"));
            // appointmentTitle,maxAttendees,date,startTime,endTime
            bwUser.write("Username,Password,Role");
            bwUser.newLine();
            for (Customer customer : customers) {
                bwUser.write(customer.getUsername() + "," + customer.getPassword() + "," + "Customer");
                bwUser.newLine();
                BufferedWriter bw = new BufferedWriter(new FileWriter(customer.getName() + "-customer.csv"));
                bw.write("Approved Appointments");
                for (Appointment appt : customer.getApprovedAppointments()) {
                    bw.write(appt.getAppointmentTitle() + "," + appt.getMaxAttendees() + "," + appt.getDate() + "," + appt.getStartTime() + "," + appt.getEndTime());
                    bw.newLine();
                }
                bw.write("Unapproved Appointments");
                for (Appointment appt : customer.getUnApprovedAppointments()) {
                    bw.write(appt.getAppointmentTitle() + "," + appt.getMaxAttendees() + "," + appt.getDate() + "," + appt.getStartTime() + "," + appt.getEndTime());
                    bw.newLine();
                }
                bw.flush();
                bw.close();
            }
            // store,calendar,description,appointmentTitle,maxAttendees,date,startTime,endTime,approved
            for (Seller seller : sellers) {
                bwUser.write(seller.getUsername() + "," + seller.getPassword() + "," + "Seller");
                bwUser.newLine();
                BufferedWriter bw = new BufferedWriter(new FileWriter(seller.getName() + "-seller.csv"));
                for (Store store : seller.getStores()) {
                    for (Cal cal : store.getCalendars()) {
                        for (Appointment appt : cal.getAppointments()) {
                            bw.write(store.getName() + "," + cal.getTitle() + "," + cal.getDescription() + "," + appt.getAppointmentTitle() + "," + appt.getMaxAttendees() + "," + appt.getDate() + "," + appt.getStartTime() + "," + appt.getEndTime());
                            bw.newLine();
                        }
                    }
                }
                bw.flush();
                bw.close();
            }
            bwUser.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Read files for sellers and customers
    public synchronized void readFiles() {
        String line = "";
        try {
            BufferedReader br = new BufferedReader(new FileReader(USER_FILE));
            line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] splitList = line.split(",");
                if (splitList[2].equals("Customer")) {
                    Customer newCustomer = new Customer(splitList[0], splitList[1], splitList[2]);
                    BufferedReader br2 = new BufferedReader(new FileReader(splitList[0] + "-customer.csv"));
                    String line2 = br2.readLine();
                    line2 = br2.readLine();
                    while (!(line2.equals("Unapproved Appointments")) && (line2 != null)) {
                        String[] splitList2 = line2.split(",");
                        Appointment newAppointment = new Appointment(splitList2[0], splitList2[1], splitList2[2], splitList2[3], splitList2[4]);
                        newCustomer.addAppointment(newAppointment);
                        line2 = br2.readLine();
                    }
                    line2 = br2.readLine();
                    while (line2 != null) {
                        String[] splitList2 = line2.split(",");
                        Appointment newAppointment = new Appointment(splitList2[0], splitList2[1], splitList2[2], splitList2[3], splitList2[4]);
                        newCustomer.addUnapprovedAppointment(newAppointment);
                        line2 = br2.readLine();
                    }
                    customers.add(newCustomer);
                    br2.close();

                } else if (splitList[2].equals("Seller")) {
                    Seller newSeller = new Seller(splitList[0], splitList[1], splitList[2]);
                    BufferedReader br2 = new BufferedReader(new FileReader(splitList[0] + "-seller.csv"));
                    String line2 = br2.readLine();
                    String currStore = "";
                    String currCalendar = "";
                    Store store = new Store("Placeholder");
                    Cal calendar = new Cal("Placeholder", "Placeholder");
                    while (line2 != null) {
                        String[] splitList2 = line2.split(",");
                        if (currStore.equals("")) {
                            store = new Store(splitList2[0]);
                            currStore = splitList2[0];
                        }
                        if (currCalendar.equals("")) {
                            calendar = new Cal(splitList2[1], splitList2[2]);
                            currCalendar = splitList2[1];
                        }
                        if (!(splitList2[1].equals(currCalendar))) {
                            store.addCalendar(calendar);
                            calendar = new Cal(splitList2[1], splitList2[2]);
                            currCalendar = splitList2[1];
                        }
                        if (!(splitList2[0].equals(currStore))) {
                            newSeller.addStore(store);
                            store = new Store(splitList2[0]);
                            currStore = splitList2[0];
                        }
                        calendar.addAppointment(new Appointment(splitList2[3], splitList2[4], splitList2[5], splitList2[6], splitList2[7]));
                        line2 = br2.readLine();

                    }
                    store.addCalendar(calendar);
                    newSeller.addStore(store);
                    sellers.add(newSeller);
                    br2.close();
                }
            }
            br.readLine();
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* write files method does this
    // Store users' information
    public synchronized void storeUserInfo() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(USER_FILE));
            for (Customer customer : customers) {
                bw.write(customer.getUsername() + "," + customer.getPassword() + "," + customer.getRole() + "," + customer.getName());
                bw.newLine();
            }
            for (Seller seller : sellers) {
                bw.write(seller.getUsername() + "," + seller.getPassword() + "," + seller.getRole() + "," + seller.getName());
            }
            bw.flush();
            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    */

    // I think read files does the same thing but all together
    /*
    // Read user information
    public synchronized void readUserInfo() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(USER_FILE));
            String line;
            while ((line = br.readLine()) != null) {
                String[] userDetail = line.split(",");
                if (userDetail.length == 3) {
                    users.add(new User(userDetail[0], userDetail[1], userDetail[2]));
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Cannot from User.csv");
        }
    }
    */


    // Add user information
    public synchronized boolean addUser(String username, String password, String role, String name) {
        if (username == null || password == null || role == null || name == null) {
            return false;
        }

        for (Customer customer : customers) {
            if (customer.getUsername().equals(username)) {
                System.out.println(EXIST_MSG);
                return false;
            }
        }

        for (Seller seller : sellers) {
            if (seller.getUsername().equals(username)) {
                System.out.println(EXIST_MSG);
                return false;
            }
        }

        if (role.equalsIgnoreCase("Customer")) {
            Customer user = new Customer(username, password, name);
            customers.add(user);
            customer = user;
        } else if (role.equalsIgnoreCase("Seller")) {
            Seller user = new Seller(username, password, name);
            sellers.add(user);
            seller = user;
        }

        writeFiles();
        return true;

    }

    // Check if users are logged in
    public boolean logIn(String username, String password) {

        for (Seller user : sellers) {
            if (user.getUsername().equals(username)) {
                if (user.getPassword().equals(password)) {
                    seller = user;
                    JOptionPane.showMessageDialog(null, SUCCESS_MSG, "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    return true;
                } else {
                    JOptionPane.showMessageDialog(null, WRONG_MSG, "Error",
                            JOptionPane.INFORMATION_MESSAGE);
                    return false;
                }
            }
        }

        System.out.println("Issue here?");

        for (Customer user : customers) {
            System.out.println("Issue here?");
            if (user.getUsername().equals(username)) {
                if (user.getPassword().equals(password)) {
                    customer = user;
                    JOptionPane.showMessageDialog(null, SUCCESS_MSG, "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    return true;
                } else {
                    JOptionPane.showMessageDialog(null, WRONG_MSG, "Error",
                            JOptionPane.INFORMATION_MESSAGE);
                    return false;
                }
            }
            System.out.println("Issue here?");
        }
        JOptionPane.showMessageDialog(null, FOUND_MSG, "Account",
                JOptionPane.INFORMATION_MESSAGE);
        return false;
    }

    // Separate the user
    public boolean initiateUser(String username, String password, String role) {
        if (role.equals("Customer")) {
            for (Customer customer : customers) {
                if (customer.getUsername().equals(username)) {
                    this.customer = customer;
                    return true;
                }
            }
        } else if (role.equals("Seller")) {
            for (Seller seller : sellers) {
                if (seller.getUsername().equals(username)) {
                    this.seller = seller;
                    return true;
                }
            }
        }
        return false;
    }


    // Edit the account if needed
    public boolean editAccount(String oldUsername, String newUsername, String newPassword) {

        for (Customer user : customers) {
            if (user.getUsername().equals(oldUsername)) {
                if (newUsername != null && !newUsername.trim().isEmpty() && !newUsername.contains(" ") && !usernameExists(newUsername)) {
                    user.setUsername(newUsername);
                }
                if (newPassword != null && !newPassword.trim().isEmpty() && !newPassword.contains(" ")) {
                    user.setPassword(newPassword);
                }
                writeFiles();
                return true;
            }
        }
        for (Seller user : sellers) {
            if (user.getUsername().equals(oldUsername)) {
                if (newUsername != null && !newUsername.trim().isEmpty() && !newUsername.contains(" ") && !usernameExists(newUsername)) {
                    user.setUsername(newUsername);
                }
                if (newPassword != null && !newPassword.trim().isEmpty() && !newPassword.contains(" ")) {
                    user.setPassword(newPassword);
                }
                writeFiles();
                return true;
            }
        }
        return false;
    }

    // Delete the account if needed
    public boolean deleteAccount(String removedUsername) {
        if (removedUsername == null || removedUsername.trim().isEmpty()) {
            return false;
        }

        Seller removedSeller = null;
        for (Seller user : sellers) {
            if (user.getUsername().equals(removedUsername)) {
                removedSeller = user;
                break;
            }
        }
        if (removedSeller != null) {
            sellers.remove(removedSeller);
            writeFiles();
            return true;
        }

        Customer removedCustomer = null;
        for (Customer user : customers) {
            if (user.getUsername().equals(removedUsername)) {
                removedCustomer = user;
                break;
            }
        }
        if (removedCustomer != null) {
            customers.remove(removedCustomer);
            writeFiles();
            return true;
        }
        return false;
    }

    // Check the username
    private synchronized boolean usernameExists(String username) {
        for (Customer user : customers) {
            if (user.getUsername().equals(username)) {
                return true;
            }
        }
        for (Seller user : sellers) {
            if (user.getUsername().equals(username)) {
                return true;
            }
        }
        return false;
    }

    private Customer getCurrentCustomer() {
        return customer;
    }

    private Seller getCurrentSeller() {
        return seller;
    }

    // List the seller statistics
    public synchronized void listStatisticsSeller(Seller seller) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Do you want to sort the dashboard: (Y/N) ");
        String sort = scanner.nextLine();
        if (sort.equals("N")) {
            while (true) {
                System.out.println("Here are your stores:");
                int incr1 = 1;
                for (Store store : seller.getStores()) {
                    System.out.println("Store #" + incr1 + ": " + store.getName());
                    incr1 += 1;
                }
                System.out.println("Choose a store number: ");
                int storeNum = scanner.nextInt();
                scanner.nextLine();

                Store actualStore = seller.getStores().get(storeNum - 1);

                ArrayList<Customer> customers = actualStore.getCustomers();
                int[] customerApptTotal = new int[customers.size()];
                for (int x : customerApptTotal) {
                    customerApptTotal[x] = 0;
                }
                for (Cal cal : actualStore.getCalendars()) {
                    for (Appointment appt : cal.getAppointments()) {
                        for (Customer customer : customers) {
                            for (Customer customer1 : appt.getApprovedBookings()) {
                                if (customer.equals(customer1)) {
                                    customerApptTotal[customers.indexOf(customer)] += 1;
                                }
                            }
                        }
                    }
                }

                incr1 = 0;
                for (Customer customer : customers) {
                    System.out.println("Customer Name: " + customer.getName() + " | Number of Appointments: " + customerApptTotal[incr1]);
                    incr1 += 1;
                }

                ArrayList<Appointment> appointments = new ArrayList<>();
                ArrayList<Integer> apptFrequency = new ArrayList<>();
                for (Cal cal : actualStore.getCalendars()) {
                    for (Appointment appt : cal.getAppointments()) {
                        appointments.add(appt);
                        int approvedBookings = appt.getApprovedBookings().size();
                        int unapprovedBookings = appt.getUnapprovedBookings().size();
                        apptFrequency.add(approvedBookings + unapprovedBookings);
                    }
                }

                incr1 = 0;
                for (Appointment appt : appointments) {
                    System.out.println("Appointment Start: " + appt.getStartTime() + " | Appointment End: " + appt.getEndTime() + " | Number of approved appointments: " + apptFrequency.get(incr1));
                    incr1++;
                }

                System.out.println("Do you want to choose another store: (Y/N)");
                String cont = scanner.nextLine();
                if (cont.equals("N")) {
                    break;
                }
            }
        }
        // Need to finish the sorting of the statistics dashboard
        /* 
        else if (sort.equals("Y")){
            while(true){
                System.out.println("Here are your stores:");
                int incr1 = 1;
                for (Store store : seller.getStores()){
                    System.out.println("Store #" + incr1 + ": " + store.getName());
                    incr1 += 1;
                }
                System.out.println("Choose a store number: ");
                int storeNum = scanner.nextInt();
                scanner.nextLine();

                Store actualStore = seller.getStores().get(storeNum-1);

                ArrayList<Customer> customers = actualStore.getCustomers();
                int[] customerApptTotal = new int[customers.size()];
                for (int x : customerApptTotal){
                    customerApptTotal[x] = 0;
                }
                for (Calendar cal : actualStore.getCalendars()){
                    for (AppointmentDetails appt : cal.getAppointments()){
                        for (Customer customer : customers){
                            for (Customer customer1 : appt.getApprovedBookings()){
                                if (customer.equals(customer1)){
                                    customerApptTotal[customers.indexOf(customer)] += 1;
                                }
                            }
                        }
                    }
                }
                
                incr1 = 0;
                for (Customer customer : customers){
                    System.out.println("Customer Name: " + customer.getName() + " | Number of Appointments: " + customerApptTotal[incr1]);
                    incr1 += 1;
                }


                ArrayList<AppointmentDetails> appointments = new ArrayList<>();
                ArrayList<Integer> apptFrequency = new ArrayList<>();
                for (Calendar cal : actualStore.getCalendars()){
                    for (AppointmentDetails appt : cal.getAppointments()){
                        appointments.add(appt);
                        int approvedBookings = appt.getApprovedBookings().size();
                        int unapprovedBookings = appt.getUnapprovedBookings().size();
                        apptFrequency.add(approvedBookings + unapprovedBookings);
                    }
                }

                incr1 = 0;
                for (AppointmentDetails appt : appointments){
                    System.out.println("Appointment Start: " + appt.getStartTime() + " | Appointment End: " + appt.getEndTime() + " | Number of bookings: " + apptFrequency.get(incr1));
                    incr1++;
                }
            }
        }*/
        scanner.close();
    }
        /* } 
         for (int i = 0; i < customers.size() - 1; i++) {
                for (int j = i + 1; j < customers.size(); j++) {
                    int appointmentsI = customers.get(i).getApprovedAppointments().size();
                    int appointmentsJ = customers.get(j).getApprovedAppointments().size();

                    if (appointmentsI < appointmentsJ) {
                        int tempAppointments = appointmentsI;

                        customers.get(i).getApprovedAppointments().clear();
                        customers.get(i).getApprovedAppointments().addAll(customers.get(j).getApprovedAppointments());


                        customers.get(j).getApprovedAppointments().clear();
                        customers.get(j).getApprovedAppointments().addAll(tempAppointments);

                        Customer tempCustomer = customers.get(i);
                        customers.set(i, customers.get(j));
                        customers.set(j, tempCustomer);
                    }
                }
            }

            for (Customer customer : customers) {
                System.out.println("Customer Name: " + customer.getName() + " | Number of Approved Appointments: " + customer.getApprovedAppointments().size());
            }
        }
    } 
        for (int i = 0; i < customers.size() - 1; i++) {
            for (int j = i + 1; j < customers.size(); j++) {
                int appointmentsI = customers.get(i).getApprovedAppointments().size();
                int appointmentsJ = customers.get(j).getApprovedAppointments().size();

                if (appointmentsI < appointmentsJ) {
                    int tempAppointments = appointmentsI;

                    customers.get(i).getApprovedAppointments().clear();
                    customers.get(i).getApprovedAppointments().addAll(customers.get(j).getApprovedAppointments());


                    customers.get(j).getApprovedAppointments().clear();
                    customers.get(j).getApprovedAppointments().addAll(tempAppointments);

                    Customer tempCustomer = customers.get(i);
                    customers.set(i, customers.get(j));
                    customers.set(j, tempCustomer);
                }
            }
        }

        for (Customer customer : customers) {
            System.out.println("Customer Name: " + customer.getName() + " | Number of Approved Appointments: " + customer.getApprovedAppointments().size());
        }
        }
        } */

    // List the customer statistics
    public synchronized void listStatisticsCustomer(Customer customer) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Do you want to sort the dashboard: (Y/N) ");
        String sort = scanner.nextLine();
        if (sort.equals("N")) {
            while (true) {
                System.out.println("Here are your stores:");
                int incr1 = 1;
                for (Seller seller : sellers) {
                    for (Store store : seller.getStores()) {
                        System.out.println("Store Number: " + incr1 + " | Store Name: " + store.getName() + " | Number of customers: " + store.getCustomers().size());
                    }
                }
                System.out.println("Choose a store number: ");
                int storeNum = scanner.nextInt();
                scanner.nextLine();

                Store actualStore = seller.getStores().get(storeNum - 1);

                ArrayList<Appointment> appointments = new ArrayList<>();
                ArrayList<Integer> apptFrequency = new ArrayList<>();
                for (Cal cal : actualStore.getCalendars()) {
                    for (Appointment appt : cal.getAppointments()) {
                        appointments.add(appt);
                        int approvedBookings = appt.getApprovedBookings().size();
                        int unapprovedBookings = appt.getUnapprovedBookings().size();
                        apptFrequency.add(approvedBookings + unapprovedBookings);
                    }
                }

                incr1 = 0;
                for (Appointment appt : appointments) {
                    System.out.println("Appointment Start: " + appt.getStartTime() + " | Appointment End: " + appt.getEndTime() + " | Number of bookings: " + apptFrequency.get(incr1));
                    incr1++;
                }
            }
        }
        scanner.close();
    }

    public void run() {

        boolean exit = true;
        boolean wantAccount = true;
        Scanner scanner = new Scanner(System.in);
        Menu menu = new Menu(this.clientSocket);
        //menu.readUserInfo(); //menu.readFiles() does the same thing
        String role = "";
        menu.readFiles();

        System.out.println("Printing users");
        for (Customer customer : customers) {
            System.out.print(customer.getUsername() + customer.getPassword());
        }
        for (Seller seller : sellers) {
            System.out.print(seller.getUsername() + seller.getPassword());
        }
        System.out.println("AAAAAAAAAAA");

        JFrame frame = new JFrame();
        frame.setAlwaysOnTop(true);
        frame.toFront();
        frame.requestFocus();

        JOptionPane.showMessageDialog(null, WELCOME_MSG, "Welcome",
                JOptionPane.INFORMATION_MESSAGE);
        System.out.println("AAAAAAAAAAA");

        synchronized (checker) {

            while (exit) {
                role = JOptionPane.showInputDialog(null, ROLE_MSG,
                        "Role", JOptionPane.QUESTION_MESSAGE);

                String haveAccount = JOptionPane.showInputDialog(null, HAVE_ACCOUNT_MSG,
                        "Account", JOptionPane.QUESTION_MESSAGE);

                //log in an account
                if (haveAccount.equalsIgnoreCase("Y")) {
                    String username = JOptionPane.showInputDialog(null, USERNAME_MSG,
                            "Username", JOptionPane.QUESTION_MESSAGE);
                    String password = JOptionPane.showInputDialog(null, PASSWORD_MSG,
                            "Password", JOptionPane.QUESTION_MESSAGE);

                    // login the account
                    if (menu.logIn(username, password)) {

                        menu.initiateUser(username, password, role);
                        System.out.println(username);
                        System.out.println(password);

                    } else {
                        JOptionPane.showMessageDialog(null, "Account log in failed", "Error",
                                JOptionPane.INFORMATION_MESSAGE);
                        continue;
                    }
                    exit = false;

                } else if (haveAccount.equalsIgnoreCase("N")) {
                    String createAccount = JOptionPane.showInputDialog(null, CREATE_ACCOUNT_MSG,
                            "Account", JOptionPane.QUESTION_MESSAGE);

                    if (createAccount.equalsIgnoreCase("Y")) {
                        //create an account
                        String username = JOptionPane.showInputDialog(null, USERNAME_MSG,
                                "Username", JOptionPane.QUESTION_MESSAGE);
                        String password = JOptionPane.showInputDialog(null, PASSWORD_MSG,
                                "Password", JOptionPane.QUESTION_MESSAGE);

                        if (menu.addUser(username, password, role, username)) {
                            JOptionPane.showMessageDialog(null, "Added user!", "Account",
                                    JOptionPane.INFORMATION_MESSAGE);
                            //store the user information
                            menu.writeFiles();
                        } else {
                            JOptionPane.showMessageDialog(null, "Account creation failed!", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                            continue;
                        }
                    } else if (createAccount.equalsIgnoreCase("N")) {
                        JOptionPane.showMessageDialog(null, THANKS_MSG, "Thanks",
                                JOptionPane.INFORMATION_MESSAGE);
                        exit = false;
                        wantAccount = false;
                        break;
                    } else {
                        JOptionPane.showMessageDialog(null, INVALID_MSG, "Error",
                                JOptionPane.INFORMATION_MESSAGE);
                        continue;
                    }
                    exit = false;
                } else {
                    JOptionPane.showMessageDialog(null, INVALID_MSG, "Error",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }

            if (wantAccount) {
                exit = true;
                while (exit) {
                    if (role.equalsIgnoreCase("Customer")) {
                        Customer currentUser = menu.getCurrentCustomer();
                        // Where the customer menu starts
                        JOptionPane.showMessageDialog(null, CUSTOMER_MSG, "Menu",
                                JOptionPane.INFORMATION_MESSAGE);
                        boolean contCustomerMenu = true;
                        while (contCustomerMenu) {
                            String[] choices = {"1 - View a calendar for a store", "2 - Make an appointment request",
                                    "3 - Cancel an appointment request", "4 - View currently approved appointments",
                                    "5 - Reschedule an appointment", "6 - View store and seller information dashboard",
                                    "7 - Export a file with currently approved appointments", "8 - Edit your account",
                                    "9 - Delete your account", "10 - Exit the menu"};
                            String selection = (String) JOptionPane.showInputDialog(null, "Choose one of the following options: ",
                                    "Menu", JOptionPane.QUESTION_MESSAGE,
                                    null, choices, choices[0]);

                            if (selection.equals("1 - View a calendar for a store")) {
                                // View a calendar for a store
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

                                String output = calendar.showCalendar();
                                JOptionPane.showMessageDialog(null, output, "Calendar",
                                        JOptionPane.INFORMATION_MESSAGE);

                            } else if (selection.equals("2 - Make an appointment request")) {
                                // Make an appointment request
                                currentUser.makeAppointment(sellers);
                                menu.writeFiles();

                            } else if (selection.equals("3 - Cancel an appointment request")) {
                                // Cancel an appointment request
                                currentUser.displayApprovedAppointments();
                                String appointmentNum = JOptionPane.showInputDialog(null, "Choose an " +
                                                "appointment" +
                                                " to cancel: ",
                                        "appointmentNum", JOptionPane.QUESTION_MESSAGE);
                                currentUser.cancelAppointment(currentUser.getApprovedAppointments().get(Integer.parseInt(appointmentNum) - 1), sellers);
                                JOptionPane.showMessageDialog(null, "Cancelled appointment!", "Success",
                                        JOptionPane.INFORMATION_MESSAGE);
                                menu.writeFiles();

                            } else if (selection.equals("4 - View currently approved appointments")) {
                                // View currently approved appointments
                                ArrayList<String> options4 = new ArrayList<>();
                                int incr1 = 1;
                                for (Appointment app : currentUser.getApprovedAppointments()) {
                                    options4.add("Appointment #" + incr1 + ": " + app.getAppointmentTitle());
                                    incr1++;
                                }

                                String[] appointmentChoices = new String[options4.size()];
                                appointmentChoices = options4.toArray(appointmentChoices);
                                String appointmentChoice = (String) JOptionPane.showInputDialog(null, "Choose the " +
                                                "Appointment you want to view:",
                                        "Calendar", JOptionPane.QUESTION_MESSAGE,
                                        null, appointmentChoices, appointmentChoices[0]);
                                int appNum = options4.indexOf(appointmentChoice);
                                Appointment app = currentUser.getApprovedAppointments().get(appNum);

                                String details = app.showDetails();
                                JOptionPane.showMessageDialog(null, details, "Appointment",
                                        JOptionPane.INFORMATION_MESSAGE);
                            } else if (selection.equals("5 - Reschedule an appointment")) {
                                // Reschedule an appointment
                                currentUser.reschedule(sellers);
                                menu.writeFiles();

                            } else if (selection.equals("6 - View store and seller information dashboard")) {
                                // View store and seller information dashboard
                                menu.listStatisticsCustomer(currentUser);

                            } else if (selection.equals("7 - Export a file with currently approved appointments")) {
                                // Export a file with currently approved appointments
                                String fileName = JOptionPane.showInputDialog(null, "What's the file name: ",
                                        "File", JOptionPane.QUESTION_MESSAGE);
                                currentUser.exportToCSV(fileName);

                            } else if (selection.equals("8 - Edit your account")) {
                                // Edit the account
                                String oldUsername = JOptionPane.showInputDialog(null, "Enter your old username: ",
                                        "Name", JOptionPane.QUESTION_MESSAGE);
                                String newUsername = JOptionPane.showInputDialog(null, "Enter your new username: ",
                                        "Name", JOptionPane.QUESTION_MESSAGE);
                                String newPassword = JOptionPane.showInputDialog(null, "Enter your new password: ",
                                        "Password", JOptionPane.QUESTION_MESSAGE);

                                if (menu.editAccount(oldUsername, newUsername, newPassword)) {
                                    JOptionPane.showMessageDialog(null, "Account edited successfully", "Error",
                                            JOptionPane.INFORMATION_MESSAGE);
                                } else {
                                    JOptionPane.showMessageDialog(null, "Failed to edit account", "Error",
                                            JOptionPane.INFORMATION_MESSAGE);
                                }
                                menu.writeFiles();

                            } else if (selection.equals("9 - Delete your account")) {
                                // Delete the account
                                String username = JOptionPane.showInputDialog(null, "Enter your username: ", "Customer",
                                        JOptionPane.INFORMATION_MESSAGE);
                                if (menu.deleteAccount(username)) {
                                    JOptionPane.showMessageDialog(null, "Account deleted successfully", "Error",
                                            JOptionPane.INFORMATION_MESSAGE);
                                } else {
                                    JOptionPane.showMessageDialog(null, "Failed to delete account", "Error",
                                            JOptionPane.INFORMATION_MESSAGE);
                                }
                                menu.writeFiles();
                                break;
                            } else if (selection.equals("10 - Exit the menu")) { // Exit the menu
                                contCustomerMenu = false;
                                exit = false;
                            } else {
                                JOptionPane.showMessageDialog(null, INVALID_MSG);
                                continue;
                            }
                            contCustomerMenu = false;
                        }

                    } else if (role.equalsIgnoreCase("Seller")) {
                        // Where the seller menu starts
                        Seller currentUser = menu.getCurrentSeller();

                        JOptionPane.showMessageDialog(null, SELLER_MSG, "Menu",
                                JOptionPane.INFORMATION_MESSAGE);

                        boolean contSellerMenu = true;

                        while (contSellerMenu) {
                            String[] choices = {"1 - Create a calendar for a store","2 - Edit a calendar for a store","3 - Delete a calendar for a store","4 - Approve/Decline customer requests","5 - View list of approved appointments by store","6 - View an information dashboard by store","7 - Move a customers appointment to a different slot in the same store","8 - Edit your account","9 - Delete your account","10 - Exit the menu"};
                            String selection = (String) JOptionPane.showInputDialog(null, "Choose one of the following options: ",
                                    "Menu", JOptionPane.QUESTION_MESSAGE,
                                    null, choices, choices[0]);

                            if (selection.equals("1 - Create a calendar for a store")) { // Create a calendar for a store
                                ArrayList<String> options = new ArrayList<>();
                                int incr1 = 1;
                                for (Store store : currentUser.getStores()) {
                                    options.add("Store #" + incr1 + ": " + store.getName());
                                    incr1++;
                                }
                                String[] storeChoices = new String[options.size()];
                                storeChoices = options.toArray(storeChoices);
                                String storeChoice = (String) JOptionPane.showInputDialog(null, "Choose the store:",
                                        "Store", JOptionPane.QUESTION_MESSAGE,
                                        null, storeChoices, storeChoices[0]);

                                int storeNum =  options.indexOf(storeChoice);
                                Store store = currentUser.getStores().get(storeNum);

                                ArrayList<String> options1 = new ArrayList<>();
                                incr1 = 0;
                                for (Cal cal : store.getCalendars()) {
                                    options1.add("Calendar #" + incr1 + ": " + cal.getTitle());
                                    incr1++;
                                }

                                String name = JOptionPane.showInputDialog(null, "What is the calendar name",
                                        "Name", JOptionPane.QUESTION_MESSAGE);
                                String description = JOptionPane.showInputDialog(null, "What is the calendar description",
                                        "Description", JOptionPane.QUESTION_MESSAGE);
                                currentUser.createCalendar(currentUser.getStores().get(storeNum), name, description);
                                JOptionPane.showMessageDialog(null, SELLER_MSG, "Added Calendar " + name + " to Store " + store.getName(),
                                        JOptionPane.INFORMATION_MESSAGE);
                                menu.writeFiles();

                            } else if (selection.equals("2 - Edit a calendar for a store")) { // Edit a calendar for a store
                                ArrayList<String> options = new ArrayList<>();
                                int incr1 = 1;
                                for (Store store1 : currentUser.getStores()) {
                                    options.add("Store #" + incr1 + ": " + store1.getName());
                                }
                                String[] storeChoices = new String[options.size()];
                                storeChoices = options.toArray(storeChoices);
                                String storeChoice = (String) JOptionPane.showInputDialog(null, "Choose the store:",
                                        "Seller", JOptionPane.QUESTION_MESSAGE,
                                        null, storeChoices, storeChoices[0]);

                                int storeNum =  options.indexOf(storeChoice);
                                Store store = currentUser.getStores().get(storeNum);

                                ArrayList<String> options1 = new ArrayList<>();
                                incr1 = 1;
                                for (Cal cal : store.getCalendars()) {
                                    options1.add("Calendar #" + incr1 + ": " + cal.getTitle());
                                    incr1++;
                                }
                                String[] calChoices = new String[options1.size()];
                                calChoices = options1.toArray(calChoices);
                                String calChoice = (String) JOptionPane.showInputDialog(null, "Choose the calendar:",
                                        "Calendar", JOptionPane.QUESTION_MESSAGE,
                                        null, calChoices, calChoices[0]);
                                int calNum = options1.indexOf(calChoice);
                                Cal cal = store.getCalendars().get(calNum);

                                String name = JOptionPane.showInputDialog(null, "What is the new calendar name",
                                        "Name", JOptionPane.QUESTION_MESSAGE);
                                String description = JOptionPane.showInputDialog(null, "What is the new calendar description",
                                        "Description", JOptionPane.QUESTION_MESSAGE);
                                currentUser.editCalendar(cal, name, description);
                                JOptionPane.showMessageDialog(null, SELLER_MSG, "Edited Calendar " + name + " to Store " + store.getName(),
                                        JOptionPane.INFORMATION_MESSAGE);
                                menu.writeFiles();

                            } else if (selection.equals("3 - Delete a calendar for a store")) { // Delete a calendar for a store
                                ArrayList<String> options = new ArrayList<>();
                                int incr1 = 1;
                                for (Store store : currentUser.getStores()) {
                                    options.add("Store #" + incr1 + ": " + store.getName());
                                    incr1++;
                                }
                                String[] storeChoices = new String[options.size()];
                                storeChoices = options.toArray(storeChoices);
                                String storeChoice = (String) JOptionPane.showInputDialog(null, "Choose the store:",
                                        "Seller", JOptionPane.QUESTION_MESSAGE,
                                        null, storeChoices, storeChoices[0]);

                                int storeNum =  options.indexOf(storeChoice);
                                Store store = currentUser.getStores().get(storeNum);

                                System.out.println("These are your calendars: ");

                                ArrayList<String> options1 = new ArrayList<>();
                                incr1 = 1;
                                for (Cal cal : store.getCalendars()) {
                                    options1.add("Calendar #" + incr1 + ": " + cal.getTitle());
                                    incr1++;
                                }
                                String[] calChoices = new String[options1.size()];
                                calChoices = options1.toArray(calChoices);
                                String calChoice = (String) JOptionPane.showInputDialog(null, "Choose the calendar:",
                                        "Calendar", JOptionPane.QUESTION_MESSAGE,
                                        null, calChoices, calChoices[0]);
                                int calNum = options1.indexOf(calChoice);
                                Cal cal = store.getCalendars().get(calNum);

                                currentUser.deleteCalendar(cal);
                                menu.writeFiles();
                            } else if (selection.equals("4 - Approve/Decline customer requests")) { // Approve/Decline customer requests

                                ArrayList<String> options = new ArrayList<>();
                                int incr1 = 1;
                                for (Store store : currentUser.getStores()) {
                                    options.add("Store #" + incr1 + ": " + store.getName());
                                    incr1++;
                                }

                                String[] storeChoices = new String[options.size()];
                                storeChoices = options.toArray(storeChoices);
                                String storeChoice = (String) JOptionPane.showInputDialog(null, "Choose the store:",
                                        "Seller", JOptionPane.QUESTION_MESSAGE,
                                        null, storeChoices, storeChoices[0]);

                                int storeNum = options.indexOf(storeChoice);
                                Store store = currentUser.getStores().get(storeNum);

                                System.out.println("These are your Unapproved Appointments: ");

                                ArrayList<String> options4 = new ArrayList<>();
                                incr1 = 1;
                                for (Appointment app : store.getUnApprovedAppointments()) {
                                    options4.add("Appointment #" + incr1 + ": " + app.getAppointmentTitle());
                                    incr1++;
                                }
                                String[] appChoices = new String[options4.size()];
                                appChoices = options4.toArray(appChoices);
                                String appChoice = (String) JOptionPane.showInputDialog(null, "Choose the Appointment" +
                                                " to Approve or Reject:",
                                        "Unapproved Appointments", JOptionPane.QUESTION_MESSAGE,
                                        null, appChoices, appChoices[0]);
                                int appNum = options4.indexOf(appChoice);
                                Appointment appointment = store.getUnApprovedAppointments().get(appNum);


                                Object[] whatToDo = {"Approve", "Reject"};

                                // Show the option dialog
                                int choice = JOptionPane.showOptionDialog(
                                        null,                      // Parent component
                                        "Would you like to Approve or Reject the Selected Appointment?",      // Message
                                        "Approve or Reject Choice",  // Title
                                        JOptionPane.YES_NO_OPTION,// Option type
                                        JOptionPane.QUESTION_MESSAGE, // Message type
                                        null,                      // Icon (default)
                                        whatToDo,                   // Options
                                        whatToDo[0]);               // Default option

                                if (choice == JOptionPane.YES_OPTION) {
                                    System.out.println("User chose to Approve");
                                    store.approveAppointment(appointment);

                                } else if (choice == JOptionPane.NO_OPTION) {
                                    System.out.println("User chose to Reject");
                                    store.declineAppointment(appointment);

                                } else {
                                    System.out.println("User closed the dialog");
                                    // User closed the dialog (X button)

                                }

                                menu.writeFiles();
                            } else if (selection.equals("5 - View list of approved appointments by store")) {
                                // View list of approved appointments by store
                                ArrayList<String> options5 = new ArrayList<>();
                                int incr1 = 1;
                                for (Store store : currentUser.getStores()) {
                                    options5.add("Store #" + incr1 + ": " + store.getName());
                                    incr1 += 1;
                                }
                                String[] storeChoices = new String[options5.size()];
                                storeChoices = options5.toArray(storeChoices);
                                String storeChoice = (String) JOptionPane.showInputDialog(null, "Choose the store:",
                                        "Store", JOptionPane.QUESTION_MESSAGE,
                                        null, storeChoices, storeChoices[0]);

                                int storeNum =  options5.indexOf(storeChoice);
                                Store store = currentUser.getStores().get(storeNum);

                                for (Cal calendar : store.getCalendars()) {
                                    calendar.showCalendar();
                                }

                            } else if (selection.equals("6 - View an information dashboard by store")) {
                                // View an information dashboard by store

                                // View list of approved appointments by store
                                ArrayList<String> options5 = new ArrayList<>();
                                int incr1 = 1;
                                for (Store store : currentUser.getStores()) {
                                    options5.add("Store #" + incr1 + ": " + store.getName());
                                    incr1 += 1;
                                }
                                String[] storeChoices = new String[options5.size()];
                                storeChoices = options5.toArray(storeChoices);
                                String storeChoice = (String) JOptionPane.showInputDialog(null, "Choose the store:",
                                        "Store", JOptionPane.QUESTION_MESSAGE,
                                        null, storeChoices, storeChoices[0]);

                                int storeNum =  options5.indexOf(storeChoice);
                                Store store = currentUser.getStores().get(storeNum);

                                for (Cal calendar : store.getCalendars()) {
                                    calendar.showCalendar();
                                }



                                menu.listStatisticsSeller(currentUser);


                            } else if (selection.equals("7 - Move a customers appointment to a different slot in the same store")) {
                                // Move a customers appointment to a different slot in the same store
                                currentUser.reschedule(customers, sellers);

                            } else if (selection.equals("8 - Edit your account")) {
                                // Edit the account

                                String oldUsername = JOptionPane.showInputDialog(null, "Enter your old username: ",
                                        "Name", JOptionPane.QUESTION_MESSAGE);
                                String newUsername = JOptionPane.showInputDialog(null, "Enter your new username: ",
                                        "Name", JOptionPane.QUESTION_MESSAGE);
                                String newPassword = JOptionPane.showInputDialog(null, "Enter your new password: ",
                                        "Password", JOptionPane.QUESTION_MESSAGE);

                                if (menu.editAccount(oldUsername, newUsername, newPassword)) {
                                    JOptionPane.showMessageDialog(null, "Account deleted successfully", "Error",
                                            JOptionPane.INFORMATION_MESSAGE);
                                } else {
                                    JOptionPane.showMessageDialog(null, "Failed to delete account", "Error",
                                            JOptionPane.INFORMATION_MESSAGE);
                                }
                                menu.writeFiles();

                            } else if (selection.equals("9 - Delete your account")) { // Delete the account
                                String username = JOptionPane.showInputDialog(null, "Enter your username: ",
                                        "Name", JOptionPane.QUESTION_MESSAGE);

                                if (menu.deleteAccount(username)) {
                                    JOptionPane.showMessageDialog(null, "Account deleted successfully", "Error",
                                            JOptionPane.INFORMATION_MESSAGE);
                                } else {
                                    JOptionPane.showMessageDialog(null, "Failed to delete account", "Error",
                                            JOptionPane.INFORMATION_MESSAGE);
                                }
                                menu.writeFiles();
                                break;

                            } else if (selection.equals("10 - Exit the menu")) {
                                // Exit the menu
                                contSellerMenu = false;
                                exit = false;
                            } else {
                                JOptionPane.showMessageDialog(null,INVALID_MSG);
                                continue;
                            }
                            contSellerMenu = false;
                        }

                    }
                    String logOut = JOptionPane.showInputDialog(null, "Do you want to log out? (Y/N)",
                            "Next", JOptionPane.QUESTION_MESSAGE);
                    if (logOut.equalsIgnoreCase("Y")) {
                        JOptionPane.showMessageDialog(null, THANKS_MSG);
                        exit = false;
                    } else if (logOut.equalsIgnoreCase("N")){
                        exit = true;
                    }
                }
            }
        }
        scanner.close();
    } // End of run method

        public static void main(String[] args) throws IOException, ClassNotFoundException {
            boolean online = true;
            boolean serverConnection = false;
            Socket socket = null;
            while (!serverConnection) {
                int port;
                do {
                    try {
                        port = Integer.parseInt(JOptionPane.showInputDialog(null,
                                "Enter port number (4242) ", "Client", JOptionPane.QUESTION_MESSAGE));
                    } catch (NumberFormatException n2) {
                        return;
                    }
                } while (port == 0);
                try {
                    socket = new Socket("localhost", port);
                    serverConnection = true;
                } catch (ConnectException ce) {
                    JOptionPane.showMessageDialog(null,
                            "A connection couldn't be made", "Client", JOptionPane.ERROR_MESSAGE);
                }
            }
            System.out.println("Connected");

            System.out.println("Testing");

    } // End of main method

} // End of class
