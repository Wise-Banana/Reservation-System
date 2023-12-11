# CS180-Project-5

1. **Reservation System ReadMe**
   This reservation system is designed to facilitate appointment scheduling between customers and sellers. The system incorporates various classes to model users, sellers, customers, stores, calendars, and appointments. It also supports features such as appointment creation, rescheduling, and account management. Below is an overview of the key classes and their functionalities.

2. **How to compile and run the project**
   - To Compile the code, run these commands in the terminal
     - javac Appointment.java
     - javac Cal.java
     - javac Customer.java
     - javac Menu.java
     - javac Seller.java
     - javac Store.java
   - Run the main program
     - java Menu
   - This is the information you have to input when running the program
     - The first thing you are prompted to input is the role
     - Then you confirm whether or not you have an account already
       - If you do, the program prompts you to input your username and password
         - If the username and password are correct, then you can move on, otherwise, it ends the program
       - If you don’t have an account, then the program will ask if you want to make an account.
       - If you want to make an account, then you will enter your username, password, and role.
     - Now, you are asked separate questions based on your role.
       - If you are a customer, these are your options:
         - View a calendar for a store
           - Prints the calendar of the store based on the seller and store you enter
         - Make an appointment request
           - Makes the appointment request (will be approved or denied by the seller)
         - Cancel an appointment request
           - Prints the approved appointments and asks you which one to cancel
         - View currently approved appointments
           - Prints the currently approved appointments
         - Reschedule an appointment
           - Reschedules the appointment
         - View store and seller information dashboard
           - This asks which store and seller you want to see, and prints the related store and seller dashboard
         - Export a file with currently approved appointments
           - Exports the file with the currently approved appointments
         - Edit your account
           - Asks for your old username, new username, and new password. Then it changes your account details based on that input.
         - Delete your account
           - Asks for your username, then deletes the account with that username
         - Exit the menu
           - Exits the menu
         - Anything else
           - Invalid input
       - If you are a seller, these are your options:
         - Create a calendar for a store
           - Prints the stores available and asks which store you want to make the calendar for. Then asks for the calendar name and calendar description.
         - Edit a calendar for a store
           - Prints the stores, asks you to select the store. Then prints the calendars for that store and asks you to pick a calendar to edit. Then it asks for the new calendar name and description.
         - Delete a calendar for a store
           - Prints the stores, asks you to select the store. Then prints the calendars for that store and asks you to pick a calendar to delete.
         - Approve/Decline customer requests
           - Prints the unapproved appointments, and you can look through them. The details of each appointment are printed, and you can decide which ones to accept or decline.
         - View list of approved appointments by store
           - Prints the approved appointments for each store.
         - View an information dashboard by store
           - This prints the related information for each store. 
         - Move a customer's appointment to a different slot in the same store
           - Reschedules the appointment to a later time
         - Edit your account
           - Asks for your old username, new username, and new password. Then it changes your account details based on that input.
         - Delete your account
           - Asks for your username, then deletes the account with that username
         - Exit the menu
           - Exits the menu
         - Anything else
           - Invalid input menu

     - Then, you can repeat the menu process for as long as you want
     - When you exit the menu, it prints a thanks message and ends the program

3. **A list of who submitted which parts of the assignment on Brightspace and Vocareum.**
  - Shreya Ramamurthy - Submitted Report on Brightspace
  - Zehui Su - Submitted Vocareum workspace.

4. **A detailed description of each class. This should include the functionality included in the class, the testing done to verify it works properly, and its relationship to other classes in the project.**
  - **User.java**
    - The User class serves as the base class for both customers and sellers. It includes fields for username, password, and role. Additionally, it maintains three lists for approved, unapproved, and declined appointments.
      - Fields:
        - username: Stores the username of the user.
        - password: Stores the password of the user.
        - role: Indicates the role of the user (Seller or Customer).
        - approvedAppointments: List of approved appointments for the user.
        - unApprovedAppointments: List of unapproved appointments for the user.
        - declinedAppointments: List of declined appointments for the user.
      - Methods (Other than getters and setters)
        - addAppointment(AppointmentDetails apptDets): Adds an unapproved appointment for the user.
      - Testing: Unit tests were performed to ensure that user information is correctly retrieved and updated.

  - **Customer.java**
    - The Customer class extends the User class and represents a customer in the system. It includes methods for making appointments, canceling appointments, viewing approved appointments, rescheduling, and exporting appointments to a CSV file.
      - Fields
        - name: Stores the name of the customer.
        - username: Stores customer username
        - password: Stores customer password
      - Methods (Other than getters and setters)
        - makeAppointment(AppointmentDetails appointment, ArrayList<Seller> sellers): Allows a customer to make an appointment.
        - cancelAppointment(AppointmentDetails appointment): Cancels an appointment.
        - viewApprovedAppointments(): Displays approved appointments.
        - reschedule(ArrayList<Seller> sellers): Reschedules an appointment.
        - exportToCSV(String fileName): Exports approved appointments to a CSV file.
        - displayApprovedAppointments(): Displays details of approved appointments.
      - Testing: Testing done for appointment-related functions, including making, canceling, and exporting appointments.

  - **Store.java**
    - The Store class represents a store in the system. It includes methods for adding and deleting calendars, getting calendars, and displaying appointments.
      - Fields
        - name: Stores the name of the store.
        - calendars: List of calendars associated with the store.
        - customers: List of customers associated with the store.
      - Methods (Other than getters and setters)
        - addCalendar(Calendar calendar): Adds a calendar to the store.
        - deleteCalendar(Calendar calendar): Deletes a calendar from the store.
        - displayAppointments(): Displays appointments for all calendars in the store.
        - approveAppointment(Appointment app): Adds the given appointment to the approved appointment list
        - declineAppointment(Appointment app): Adds the given appointment to the declined appointment list
      - Testing: Tested store manipulation functions to ensure proper addition and removal of calendars.

  - **Seller.java**
    - The Seller class extends the User class and represents a seller in the system. It includes methods for rescheduling appointments, importing appointments from a CSV file, confirming appointments, viewing approved appointments by store, creating, editing, and deleting calendars, and obtaining a list of calendars.
      - Fields
        - name: Stores the name of the seller.
        - stores: List of stores associated with the seller.
      - Methods (Other than getters and setters)
        - reschedule(ArrayList<Customer> customers, ArrayList<Seller> sellers): Reschedules an appointment for a customer.
        - importFile(String filePath): Imports appointments from a CSV file.
        - confirmAppointment(AppointmentDetails appointment): Confirms or declines an appointment.
        - viewApprovedAppointmentsByStore(): Displays approved appointments organized by store.
        - createCalendar(Store store, String title, String description): Creates a new calendar for a store.
        - editCalendar(Calendar calendar, String newTitle, String newDescription): Edits the details of a calendar.
        - deleteCalendar(Calendar calendar): Deletes a calendar from the store.
        - getCalendars(): Retrieves an array of calendars associated with the seller.
      - Testing: Testing performed on import/export functions, appointment rescheduling, and seller-specific operations.

  - **Calendar.java**
    - The Calendar class represents a calendar associated with a store. It includes methods for adding and displaying appointments.
      - Fields
        - title: Stores the title of the calendar.
        - description: Stores the description of the calendar.
        - appointments: List of appointments associated with the calendar.
        - lastModified: last modified appointment
      - Methods (Other than getters and setters)
        - addAppointment(AppointmentDetails appointment): Adds an appointment to the calendar.
        - removeApprovedAppointment(Appointment appointment): Removes appointment from calendar.
        - showCalendar(): Displays appointments in the calendar.
      - Testing: Tested appointment management within a calendar, ensuring proper addition, deletion, and display.


  - **Menu.java**
    - The Menu class serves as the main class, providing a menu-driven interface for users. It includes methods for storing and reading user information, adding users, logging in, editing accounts, deleting accounts, and running role-specific menus for customers and sellers.
      - Fields
        - Static Strings: Constants for messages and file names.
        - ArrayList<Customer> customers: List of customer users.
        - ArrayList<Seller> sellers: List of seller users.
      - Methods (Other than getters and setters)
        - storeUserInfo(ArrayList<User> users): Writes user information to the USER_FILE (CSV file).
        - readUserInfo(): Reads user information from the USER_FILE and populates the users list.
        - addUser(String username, String password, String role): Adds a new user to the system and updates the USER_FILE.
        - logIn(String username, String password): Authenticates a user by checking the username and password.
        - editAccount(String oldUsername, String newUsername, String newPassword): Edits the username and password of an existing user.
        - deleteAccount(String removedUsername): Deletes a user account.
        - main(String[] args): The main method that represents the menu-driven interface for the reservation system.
      - Testing: Testing of menu-driven functionalities, including account creation, login, and role-based menu navigation.

  - **Application.java**
    - The Application class serves as the entry point for running the appointment reservation system. It compiles and executes the main functionality provided by the Menu class, initiating the menu-driven interface for users.
      - Fields
        - ArrayList<Store> stores: Holds the list of stores in the system.
        - ArrayList<Seller> sellers: List of seller users in the system.
        - ArrayList<Customer> customers: List of customer users in the system.
      - Methods (Other than getters and setters)
        - addStore(Store newStore): Adds a new store to the system.
        - getStores(): Returns the list of stores in the system.
        - createSeller(String name, String username, String password): Creates a new seller and adds it to the system.
        - createCustomer(String name, String username, String password): Creates a new customer and adds it to the system.
      - Testing: Tested the initiation of the application and user interaction with the system.
  
   - **Appointment.java**
      
     - Fields
        - appointmentTitle: Stores the title of the appointment.
        - maxAttendees:  Stores the maximum number of attendees.
        - date: Stores the date of the appointment.
        - startTime:Stores the start time of the appointment.
        - endTime: Stores the end time of the appointment.
        - unapprovedBookings: Number of unapproved bookings.
        - approvedBookings: Number of approved bookings.
        - lastModified: Stores the timestamp of the last modification.
      - Methods (Other than getters and setters)
        - isTimeSlotAvailable(String startTime, String endTime, String date): Checks if a time slot is available.
        - showDetails(): Displays details of the appointment.
       - Testing: Tested time slot availability checks and appointment details display.
