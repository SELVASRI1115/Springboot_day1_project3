# Ticket Management System

A simple Java Maven project developed for practicing Object-Oriented Programming concepts such as classes, objects, constructors, and object relationships.

---

## Features

* Create and manage users
* Create tickets assigned to users
* Display ticket details
* Display associated user details
* Maven project structure

---

## Technologies Used

* Java
* Maven
* Git
* GitHub
* VS Code

---

## Project Structure

```text id="m7x2qp"
day1project3
│
├── src
│   ├── main
│   │   └── java
│   │       └── com
│   │           └── day1project3
│   │               ├── Main.java
│   │               ├── User.java
│   │               └── Ticket.java
│
├── pom.xml
├── README.md
└── .gitignore
```

---

## Classes

### User Class

Contains:

* userId
* userName
* email

### Ticket Class

Contains:

* ticketId
* title
* description
* status
* reference to User object

---

## How to Run

### Compile Project
mvn clean compile

### Run Project
mvn exec:java
---

## Sample Output

```text id="r5n1vk"
===== Ticket 1 =====
Ticket Id    : 1
Title        : Login Issue
Description  : Unable to login into system
Status       : Open

User Details
User Id   : 101
User Name : Selvasri
Email     : selva@gmail.com
```

---

## Author

Selvasri
