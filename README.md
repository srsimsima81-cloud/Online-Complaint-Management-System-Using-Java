# Online Complaint Management System Using Java

![Java](https://img.shields.io/badge/Java-17-orange)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-blue)
![OOP](https://img.shields.io/badge/Concepts-OOP-green)
![Storage](https://img.shields.io/badge/Storage-File%20Based-yellow)

A desktop-based **Online Complaint Management System** developed using **Java Swing and Object-Oriented Programming principles**. The application provides a structured platform where users can submit complaints, track complaint status, and communicate issues, while administrators can manage, assign, update, and resolve complaints efficiently.

---

# Project Overview

Manual complaint handling often creates problems such as:

- Lack of complaint tracking
- Poor communication between users and support teams
- Delayed resolutions
- No proper complaint history
- Difficulty in monitoring pending issues

This project solves these problems by providing a digital complaint workflow system with user and administrator roles.

The system follows a structured complaint lifecycle:

```
User Registration
        |
        ↓
Login Authentication
        |
        ↓
Submit Complaint
        |
        ↓
Generate Complaint ID
        |
        ↓
Admin Review
        |
        ↓
Assign Complaint
        |
        ↓
Update Status
        |
        ↓
Resolution
        |
        ↓
Complaint Closure
```

---

# Features

## User Features

- User registration
- Secure login authentication
- Submit new complaints
- Automatic complaint ID generation
- Select complaint category
- Set complaint priority
- View submitted complaints
- Track complaint status


## Admin Features

- Admin authentication
- View all complaints
- Search complaints
- Assign complaints
- Update complaint status
- Add resolution notes
- Manage complaint lifecycle


---

# Complaint Status Workflow

The system supports the following statuses:

| Status | Description |
|---|---|
| OPEN | Complaint submitted by user |
| ASSIGNED | Complaint assigned to support/admin |
| IN_PROGRESS | Issue is being investigated |
| RESOLVED | Solution provided |
| CLOSED | Complaint completed |
| REJECTED | Complaint rejected |


---

# Technology Stack

## Programming Language

- Java 17+

## GUI Framework

- Java Swing

## Storage

- File Handling
- Text-based persistence

## Development Environment

- Visual Studio Code

## Architecture

- Object-Oriented Programming
- MVC-inspired layered structure


---

# Project Architecture

```
                 Java Swing GUI

                       |

                       ↓

              Service Layer

                       |

                       ↓

             Repository Layer

                       |

                       ↓

              File Storage

```

---

# Folder Structure

```
Online-Complaint-Management-System-Java

│
├── src
│
│   ├── model
│   │    ├── User.java
│   │    ├── Complaint.java
│   │    ├── Role.java
│   │    ├── Status.java
│   │    ├── Priority.java
│   │    └── Category.java
│   │
│   ├── service
│   │    ├── UserService.java
│   │    └── ComplaintService.java
│   │
│   ├── repository
│   │    ├── UserRepository.java
│   │    └── ComplaintRepository.java
│   │
│   ├── utility
│   │    ├── Validator.java
│   │    ├── IDGenerator.java
│   │    └── FileManager.java
│   │
│   ├── ui
│   │    ├── LoginFrame.java
│   │    ├── RegisterFrame.java
│   │    ├── UserDashboard.java
│   │    ├── ComplaintForm.java
│   │    └── AdminDashboard.java
│   │
│   └── main
│        └── Main.java
│
├── data
│    ├── users.txt
│    └── complaints.txt
│
├── screenshots
│
└── README.md

```

---

# Java Concepts Used

## Object-Oriented Programming

### Encapsulation

Private variables with getter/setter methods protect object data.

Example:

```java
private String complaintId;
```

---

### Classes and Objects

Real-world entities are represented using classes:

- User
- Complaint
- Admin


---

### Enumeration

Enums provide fixed values:

```java
Status.OPEN
Status.RESOLVED
Status.CLOSED
```

---

### Collections

Used for storing dynamic data:

```java
ArrayList<Complaint>
```

---

### Exception Handling

Handles file and runtime errors safely.

---

### File Handling

Stores application data without external databases.

---



# How To Run

## Prerequisites

Install:

- Java JDK 17+
- VS Code
- Java Extension Pack


Check Java:

```bash
java -version
```

---

# Running From Terminal

Navigate to project:

```bash
cd Online-Complaint-Management-System-Java
```

Compile:

```bash
javac -d bin src/model/*.java src/repository/*.java src/service/*.java src/utility/*.java src/ui/*.java src/main/Main.java
```

Run:

```bash
java -cp bin main.Main
```

---

# Default Admin Account

The application automatically creates an admin account.

```
Email:
admin@gmail.com

Password:
admin123
```

---

# Sample Workflow

## User

1. Register account
2. Login
3. Submit complaint

Example:

```
Title:
Network Problem

Category:
TECHNICAL

Priority:
HIGH
```

Generated:

```
Complaint ID:
CMP20260717153010
```


---

## Admin

1. Login
2. View complaint
3. Assign complaint
4. Update status

Example:

```
OPEN
   ↓
ASSIGNED
   ↓
IN_PROGRESS
   ↓
RESOLVED
   ↓
CLOSED
```

---

# Testing

The application was tested for:

| Test Case | Result |
|-|-|
| User Registration | Passed |
| Duplicate Email Validation | Passed |
| Login Authentication | Passed |
| Complaint Creation | Passed |
| Complaint Search | Passed |
| Status Update | Passed |
| File Persistence | Passed |
| Admin Operations | Passed |


---

# Future Enhancements

Possible improvements:

- JDBC + MySQL database integration
- Spring Boot REST API backend
- JWT authentication
- Email notifications
- Complaint analytics dashboard
- Role-based permissions
- AI-based complaint classification
- Cloud deployment
- Mobile application support


---

# Learning Outcomes

Through this project, the following skills were developed:

- Java OOP design
- GUI development using Swing
- File handling
- Layered application architecture
- Business logic implementation
- Input validation
- Software project organization
- GitHub project documentation


---

# Industry Relevance

Complaint management systems are widely used in:

- Customer support platforms
- IT service desks
- Educational institutions
- Banking systems
- Government grievance portals
- Employee support systems


This project demonstrates practical understanding of:

- Workflow management
- CRUD operations
- Authentication
- Data persistence
- Enterprise application design


---

