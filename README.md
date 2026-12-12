# Hotel Reservation System

A simple Hotel Reservation System built using Core Java. I created this project to practise object-oriented programming concepts by modelling common hotel operations such as room management, user roles, bookings and payments.

## Features

- Create and display hotel room details.
- Support different user roles: Admin, Manager and Customer.
- Demonstrate user login through method overriding.
- Model online and walk-in bookings.
- Display booking details.
- Demonstrate payment handling using a UPI payment implementation.
- Compare room objects using `equals()` and `hashCode()`.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)

## Concepts Practised

- Encapsulation
- Inheritance
- Polymorphism
- Abstraction
- Abstract classes
- Interfaces
- Constructors and constructor overloading
- Method overriding
- `equals()` and `hashCode()`

## Project Structure

```text
HotelManagement/
│
├── Admin.java
├── Booking.java
├── Customer.java
├── Main.java
├── Manager.java
├── OnlineBooking.java
├── Payment.java
├── Room.java
├── UpiPayment.java
├── User.java
├── WalkInBooking.java
└── README.md
```

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/krwt311-netizen/hotel-reservation-system.git
```

2. Open the project folder.

3. Compile the Java files:

```bash
javac *.java
```

4. Run the application:

```bash
java Main
```

## Current Status

This is a learning project built with Core Java. I'm using it to strengthen my understanding of OOP and Java fundamentals.

Future improvements may include database integration using PostgreSQL and migrating the application to Spring Boot.