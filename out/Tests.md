Test 1: User log in
1. User lauches application 
2. Types in port number
3. User enters seller/customer status
4. User indicates if they have an account 
5. User types in username
6. User types in password

Expected result: the program verifies the username and password and logs in the user, otherwise displays error

Test Status: Passed


*The following test cases are if the user is logged in as a Seller*

Test 2: Creating a calendar
1. Choose option 1
2. Choose a store
3. Type in a calendar name
4. Type in a calendar description

Expected result: the program creates a calendar in the specific store

Test Status: passed

Test 3: Editing a calendar
1. Choose option 2
2. Choose a store
3. Choose a calendar
3. Type in a new calendar name
4. Type in a new calendar description

Expected result: the program edits the specified calendar in the specific store

Test Status: passed

Test 4: Deleting a calendar 
1. Choose option 3
2. Choose the store
3. Choose the calendar

Expected result: the program deletes the specified calendar in the specific store

Test Status: passed

Test 5: Approves or declines unapproved appoinments
1. Choose option 4
2. Choose the store

if there are appointments:
3. Choose the appointment
4. Choose to approve or decline the appointment

if there are no appointments:
3. Shows there are no appointments to approve or decline

Expected result: the program approves or declines the specified appointment

Test Status: passed

Test 6: View list of approved appoints by store
1. Choose option 5
2. Choose a store

Expected result: displays appointments in specified store

Test Status: passed

Test 7: View information dashboard by store
1. Choose option 6
2. Choose a store

Expected result: displays information for specified store

Test Status: passed

Test 8: Rescheduling a customer 
1. Choose option 7
2. Choose a store
3. Choose a calendar
4. Choose the appointment to move the customer from
5. Choose the customer
6. Choose the new calendar
7. Choose the new appointment to move the customer to

Expected result: The program should move the customer from the old appointment to the new one

Test Status: passed

Test 9: Edit your account 
1. Choose option 8
2. Enter your old username
3. Enter your new username
4. Enter your new password


Expected result: The program should move the customer from the old appointment to the new one

*The following test cases are if the user is logged in as a Customer*

Test 10: Viewing a calendar for a store
1. Choose option 1
2. Choose a seller
3. Choose a store
4. Choose a calendar

Expected result: the program shows the specific calendar information

Test Status: passed

Test 11: Request an appointment
1. Choose option 2
2. Choose a seller
3. Choose a store
3. Choose a calendar
4. Choose an appointment

Expected result: the program makes the appointment request

Test Status: passed

Test 12: Deleting an appointment request
1. Choose option 3
2. Choose the seller
3. Choose the store
4. Choose the calendar
5. Choose an appointment

Expected result: the program deletes the specified appointment in the specified store and calendar

Test Status: passed

Test 13: view currently approved appoinments
1. Choose option 4
2. Choose the appointment

Expected result: the program shows the information for the specified appointments

Test Status: passed

Test 14: Rescheduling an appointment
1. Choose option 5
2. Choose the current seller
3. Choose the current store
4. Choose the current calendar
5. Choose the current appointment
6. Choose the new seller
7. Choose the new store
8. Choose the new calendar
9. Choose a new appointment

Expected result: The program moves the booking from the old appointment to the new appointment

Test Status: passed

Test 15: View information dashboard
1. Choose option 6
2. Choose whether to sort
3. Choose the current seller
4. Choose the current store
5. Choose whether to continue choosing another store

Expected result: shows information dashboard for the specified store

Test Status: passed

Test 16: Export a file with currently approved appointments
1. Choose option 7
2. Enter the file name

Expected result: Creates the file with approved appointments

Test Status: passed

Test 17: Edit your account 
1. Choose option 8
2. Enter your old username
3. Enter your new username
4. Enter your new password