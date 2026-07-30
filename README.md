# 🔥 Fire Alarm System (Java)

A simple **Java console application** that simulates a **Fire Alarm Detection System** using temperature and smoke sensor values.

The application determines whether the environment is safe, indicates a possible fire risk, or detects a fire based on predefined thresholds. It also logs every detection event with a timestamp into a text file for future reference.

---

## 🚀 Features

* Detects fire based on temperature and smoke levels
* Displays real-time alert messages
* Handles invalid user input gracefully
* Saves detection history to a log file
* Uses Object-Oriented Programming (OOP) concepts
* Simple and lightweight Java console application

---

## 🛠️ Tech Stack

* Java
* Java IO (FileWriter)
* Java Time API (LocalDateTime)
* Scanner
* Exception Handling
* Object-Oriented Programming (OOP)

---

## 📁 Project Structure

```text
FireAlarmSystem/
│
├── FireDetectorWithAlert.java
├── fire_logs.txt        (Generated automatically)
└── README.md
```

---

## ⚙️ Fire Detection Logic

The system evaluates temperature and smoke values using the following rules:

| Temperature | Smoke Level | Result                                        |
| ----------- | ----------- | --------------------------------------------- |
| > 60°C      | > 70        | 🚨 Fire Detected! Activate Alarm & Sprinklers |
| > 60°C      | ≤ 70        | ⚠ Warning: Possible Fire Risk                 |
| ≤ 60°C      | > 70        | ⚠ Warning: Possible Fire Risk                 |
| ≤ 60°C      | ≤ 70        | ✅ Environment Safe                            |

---

## ▶️ How to Run

### Compile

```bash
javac FireDetectorWithAlert.java
```

### Run

```bash
java FireDetectorWithAlert
```

---

## 💻 Sample Execution

### Example 1 – Fire Detected

```text
Enter temperature (°C)
80

Enter smoke level (0-100)
90

🚨 Fire Detected! Active Alarm & Sprinklers.
📁 Logs saved in fire_logs.txt
```

---

### Example 2 – Fire Warning

```text
Enter temperature (°C)
65

Enter smoke level (0-100)
40

⚠ Warning: Possible Fire Risk.
📁 Logs saved in fire_logs.txt
```

---

### Example 3 – Safe Environment

```text
Enter temperature (°C)
35

Enter smoke level (0-100)
25

✅ Environment Safe.
📁 Logs saved in fire_logs.txt
```

---

## 📄 Log File

Every execution is stored in **fire_logs.txt** with the current timestamp.

Example:

```text
2026-07-30T16:10:45.123 | Temp: 80°C | Smoke: 90 | Result: 🚨 Fire Detected! Active Alarm & Sprinklers.
2026-07-30T16:12:18.457 | Temp: 35°C | Smoke: 20 | Result: ✅ Environment Safe.
```

---

## 🏗️ Project Workflow

```text
User Input
     │
     ▼
Temperature & Smoke Reading
     │
     ▼
Fire Detection Logic
     │
     ▼
Display Alert
     │
     ▼
Save Detection Log
```

---

## 📚 Concepts Demonstrated

* Classes and Objects
* Constructors
* Conditional Statements
* File Handling
* Exception Handling
* User Input with Scanner
* Date and Time API
* Console-Based Application Development

---


## 🎯 Learning Objectives

This project is ideal for beginners and intermediate Java developers to understand:

* Object-Oriented Programming
* File handling
* Exception handling
* Console application development
* Basic simulation of a real-world fire monitoring system

---

## 👨‍💻 Author

**Simnani Abbasi**

Java Full Stack Developer

**Skills:** Java • Spring Boot • REST APIs • MySQL • AWS • Golang • React
