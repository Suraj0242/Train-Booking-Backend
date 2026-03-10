# Train Ticket Booking System (Java Backend)

This project is a console-based Train Ticket Booking System developed in Java.  
It simulates the core functionality of a railway reservation system, allowing users to book tickets, cancel bookings, and manage seat availability.

The application is built using Object-Oriented Programming principles and stores booking data using JSON persistence.

---

## Features

- Book train tickets
- Cancel bookings
- Check seat availability
- Manage passenger details
- JSON-based data storage
- Secure authentication using BCrypt hashing

---

## Tech Stack

- Java
- Object-Oriented Programming (OOP)
- JSON Data Handling
- Jackson Library
- BCrypt Password Hashing

---

## Project Structure


src
│
├── model
│ Passenger.java
│ Ticket.java
│
├── service
│ BookingService.java
│
├── util
│ JsonUtil.java
│
└── Main.java


---

## How It Works

1. User selects booking options.
2. Passenger details are captured.
3. Seat availability is checked.
4. Ticket is generated if seats are available.
5. Booking information is stored in JSON format.

---

## Example Workflow

1. Start the application
2. Choose an option from the menu


Book Ticket

Cancel Ticket

View Bookings

Exit


3. Enter passenger details
4. System allocates seat and stores booking data.

---

## Installation & Running

### 1. Clone the repository


git clone https://github.com/Suraj0242/train-ticket-booking-system.git


### 2. Navigate to project folder


cd train-ticket-booking-system


### 3. Compile the project


javac Main.java


### 4. Run the application


java Main


---

## Learning Outcomes

Through this project I learned:

- Applying Object-Oriented Programming concepts
- Managing structured data using JSON
- Implementing secure authentication with BCrypt
- Designing simple backend logic for reservation systems

---

## Future Improvements

- Convert to a REST API using Spring Boot
- Add database integration (MySQL)
- Implement user authentication and roles
- Add web interface

---

## Author

Suraj Kumar  
GitHub: https://github.com/Suraj0242
