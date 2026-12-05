# Reely – Cinema Ticket Reservation System

A desktop-based cinema ticket reservation application developed using Java Swing, designed to provide an interactive and convenient movie booking experience.

## CORE WORKFLOW

Reely is a Java-based Cinema Ticket Reservation System developed as an academic group project. It allows users to browse available movies, explore movie details, select screening schedules, choose seats, and simulate ticket reservations through an interactive graphical user interface.

The system also incorporates QR code generation using ZXing, allowing individual movie tickets to have unique QR codes containing relevant reservation information, such as the movie title, seat number, screening date, and time.

Reely aims to demonstrate the practical application of object-oriented programming, graphical user interface development, and software design patterns in building a desktop-based cinema reservation system.

## Core Workflow

The reservation process follows these steps:

1. Browse available movies.
2. View movie details.
3. Select a preferred screening schedule.
4. Choose available seats.
5. Review reservation details.
6. Confirm the reservation.
7. Generate a unique QR-coded ticket.
8. View the booking confirmation and ticket information.

## Objectives
- Develop a user-friendly interface for a movie ticket reservation service.
- Allow users to browse movies and view their details.
- Provide an interactive seat selection and ticket reservation experience.
- Simulate the movie booking and confirmation process.
- Generate unique QR codes for individual movie tickets using ZXing.
- Display ticket information through generated QR codes.
- Demonstrate the basic workflow of an online movie ticket reservation platform.


## System Features

Reely is divided into two main modules: the User Module and the Administrator Module. Each module provides specific functionalities based on the user's role within the application.

### User Module

The User Module allows customers to browse available movies, make simulated reservations, and manage their purchased tickets.

- **Movie Browsing** – Display a collection of available movies with posters, titles, genres, and descriptions.
- **Movie Details** – View movie information, duration, ratings, and available schedules.
- **Schedule Selection** – Choose a preferred movie date and screening time.
- **Seat Selection** – Display a visual seating arrangement where users can select available seats.
- **Ticket Reservation** – Simulate the reservation process and display booking details.
- **Booking Confirmation** – Generate a sample booking confirmation with a unique reservation number.
- **QR Code Generation** – Generate a unique QR code for every reserved ticket using ZXing.
- **Ticket Information** – Include movie title, cinema, seat number, screening date, time, and reservation number in the QR code.
- **QR Code Scanning** – Allow generated QR codes to be scanned using a phone or QR code reader to view the ticket information.
- **Reservation History** – Display previously simulated reservations during the application session.
- **Ticket Access Control** – Restricts users to viewing only their own purchased tickets, preventing unauthorized access to other users' reservations.

### Administrator Module

The Administrator Module provides administrative functionalities for managing movie information, screening schedules, and customer reservations.

- **Administrator Authentication** – Allows authorized administrators to access administrative functionalities.
- **Movie Management** – Provide interface options to add, edit, and remove movies.
- **Schedule Management** – Provide options for managing movie schedules.
- **Reservation Management** – Display simulated customer reservations.
- **Dashboard** – Display sample statistics such as available movies, total reservations, and simulated ticket sales.
 
## Partially Implemented Features

- **QR Code Scanning** – QR codes can be generated for individual movie tickets. However, the complete in-application scanning and ticket information retrieval functionality is still under development.

## Future Improvements

- **Enhanced GUI** – Further improve the visual design, responsiveness, and navigation of the application.
- **Complete QR Code Scanning** – Implement and finalize QR code scanning functionality to retrieve and display ticket information.

## Technologies Used

| Technology | Purpose |
|---|---|
| **Java** | Main programming language used to develop the application. |
| **Java Swing** | Used to build the graphical user interface (GUI). |
| **Maven** | Used for project management and dependency handling. |
| **ZXing** | Library used to generate QR codes for movie tickets. |
| **IntelliJ IDEA** | Integrated development environment (IDE) used for development. |
| **Git** | Used for version control and tracking code changes. |
| **GitHub** | Used for repository hosting and team collaboration. |

## Design Patterns Used

Reely applies selected software design patterns to improve code organization, maintainability, and flexibility.

### 1. Factory Pattern

The Factory Pattern is used to centralize object creation. Instead of creating objects directly in multiple parts of the application, the factory handles the creation process based on the required type.

### 2. Proxy Pattern

The Proxy Pattern acts as an intermediary that controls access to certain objects or functionalities. It can help manage access to protected resources and enforce authorization rules.

### 3. Decorator Pattern

The Decorator Pattern allows additional responsibilities or features to be added to an object without modifying its original class. It provides a flexible way to extend functionality.

## Application Screenshots

This section showcases the graphical user interface of Reely and its main features.

### 1. Login and Registration

![Login Screen](docs/screenshots/login.png)

![Registration Screen](docs/screenshots/registration.png)

### 2. Movie Browsing and Selection

![Movie Selection](docs/screenshots/main-dashboard.png)

![Movie Details](docs/screenshots/movie-details.png)

### 3. Seat Selection and Reservation

![Seat Selection](docs/screenshots/seat-selection.png)

![Booking Confirmation](docs/screenshots/booking-confirmation.png)

### 4. QR Code Ticket

![QR Code Ticket](docs/screenshots/qr-ticket.png)

### 5. Administrator Dashboard

![Admin Dashboard](docs/screenshots/admin-dashboard.png)

## System Documentation

This section presents the UML diagrams used during the planning and development of Reely. These diagrams provide an overview of the system's structure and functionality.

### 1. Use-Case Diagram

The Use-Case Diagram illustrates the interactions between the system's actors, particularly the User and Administrator, and the functionalities available to them.

![Reely Use-Case Diagram](docs/diagrams/use-case-diagram.png)

### 2. Class Diagram

The Class Diagram presents the system's classes, their attributes, methods, and relationships. It provides an overview of the application's object-oriented structure.

[View Class Diagram](ClassDiagram.md)

## Installation and Setup

### Prerequisites
- JDK 19 or compatible configured Java environment
- IntelliJ IDEA or another Java IDE
- Git

### Clone the Repository

git clone https://github.com/nirennn07/MyTicket.git

### Open the Project

1. Open IntelliJ IDEA.
2. Select Open and locate the cloned repository.
3. Allow Maven to load the project.
4. Wait for the dependencies to finish downloading.

### Run the Application

1. Locate the main application class.
2. Run the main method.
3. The Reely application should launch.

## Project Structure

- **model** – Contains application data classes, including movies, users, schedules, seats, and reservations.
- **service** – Handles application logic, reservation processing, and QR code generation.
- **view** – Contains Java Swing forms and graphical user interfaces.
- **util** – Contains helper classes and utility functions.

## Team Members

- Member 1: [Angan-angan, Abegail]
- Member 2: [Batan, Daniel John]
- Member 3: [Lauron, Renz Jireyl]
- Member 4: [Pineda, Kryztof]
- Member 5: [Villacarlos, Jundel Rye]

## Project Limitations

- The application does not use an actual database or backend server.
- Movie reservations and transactions are simulated.
- User accounts and reservation information are not permanently stored.
- QR codes are generated for demonstration and ticket information purposes.
- QR code generation does not provide real payment processing or online ticket verification.



















