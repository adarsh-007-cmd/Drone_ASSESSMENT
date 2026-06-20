# Drone Fleet Management System

## Overview

The Drone Fleet Management System is a Spring Boot and Thymeleaf web application that helps monitor and manage a fleet of drones. The application provides a dashboard to view drone information, search drones, filter by status, sort by battery level, and view detailed information for individual drones.

## Features

### Dashboard

* View all available drones in a tabular format.
* Display drone battery percentage with a visual battery indicator.
* View drone status and current location.

### Search

* Search drones by:

  * Drone ID
  * Drone Name
  * Location

### Filter

* Filter drones based on operational status:

  * Flying
  * Idle
  * Charging

### Sorting

* Sort drones by battery level:

  * High to Low
  * Low to High

### Drone Details

* View complete information for a selected drone:

  * Drone ID
  * Drone Name
  * Battery Percentage
  * Status
  * Location
  * Altitude
  * Speed
  * Last Updated Time

### Reset

* Restore the complete drone list after applying search, filter, or sort operations.

---

## Technology Stack

### Backend

* Java
* Spring Boot
* Spring MVC

### Frontend

* Thymeleaf
* HTML5
* CSS3

### Build Tool

* Maven

---

## Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.jsp
│   │       ├── Controller
│   │       │   └── ControllerClass.java
│   │       ├── Service
│   │       │   └── ServiceClass.java
│   │       ├── Repository
│   │       │   └── RepositoryClass.java
│   │       └── ViewModel
│   │           └── ModelClass.java
│   │
│   └── resources
│       ├── templates
│       │   ├── drone_list.html
│       │   └── drone_detail.html
│       └── static
│           └── css
│               └── style.css
```

---

## Application Workflow

1. User opens the application.
2. The dashboard displays all drones.
3. Users can:

   * Search drones using keywords.
   * Filter drones by status.
   * Sort drones by battery percentage.
4. Clicking the "View" link displays detailed information about the selected drone.
5. Clicking "Reset" returns to the complete drone list.

---

## Sample Drone Data

| Drone ID | Name              | Battery | Status   | Location  |
| -------- | ----------------- | ------- | -------- | --------- |
| GA-001   | Survey Drone      | 85%     | Flying   | Mysore    |
| GA-002   | Spray Drone       | 42%     | Idle     | Mandya    |
| GA-003   | Mapping Drone     | 18%     | Charging | Bangalore |
| GA-004   | Inspection Drone  | 67%     | Flying   | Tumkur    |
| GA-005   | Agriculture Drone | 95%     | Idle     | Hassan    |

---

## Running the Application

### Prerequisites

* Java 17 or later
* Maven 3.8+

### Clone the Repository

```bash
git clone <repository-url>
cd drone-fleet-management
```

### Build the Project

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

### Access the Application

Open your browser and navigate to:

```text
http://localhost:8080/
```

---

## Future Enhancements

* Database integration using MySQL or PostgreSQL.
* Add/Edit/Delete drone operations.
* Real-time drone status tracking.
* User authentication and authorization.
* REST API integration.
* Dashboard analytics and reporting.
* Pagination and advanced filtering.

---

## Learning Outcomes

This project demonstrates:

* Spring Boot application development
* MVC architecture implementation
* Dependency Injection
* Thymeleaf template rendering
* Layered architecture (Controller-Service-Repository)
* Java Stream API operations
* Search, Filter, and Sorting functionality
* Dynamic web page rendering using Spring MVC

---

## Author

Developed as a Spring Boot MVC learning project for managing and monitoring a drone fleet.
