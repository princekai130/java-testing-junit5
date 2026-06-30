# Java Unit and Integration Testing Simulation

This repository contains a simulation project demonstrating the implementation of **Unit Testing** and **Integration Testing** using **Java** and the **JUnit 5** framework. This project was developed as part of a Software Quality / Software Testing course assignment.

## Tech Stack & Tools
* **Language:** Java (JDK 25)
* **Build System:** Maven
* **Testing Framework:** JUnit 5 (Jupiter)
* **IDE:** IntelliJ IDEA

## Program Structure & Test Scenarios
The project focuses on testing the `SESimpleAdd` class, which handles basic mathematical operations and data type conversions.

1. **Unit Testing:** Tests the `add()`, `multiply()`, and `subtract()` methods in isolation using various input combinations (including positive and negative integers).
2. **Integration Testing:** Tests the `AddString()` method. This scenario evaluates the integration of the data flow, verifying the application's ability to parse `String` inputs into `Integer` types and successfully execute the internal addition logic. It also tests error-handling boundaries using `NumberFormatException`.

## Getting Started

### Prerequisites
Make sure you have JDK 25 and Maven installed on your local machine.

### Installation & Running Tests
1. Clone this repository:
   ```bash
   git clone [https://github.com/your-username/repository-name.git](https://github.com/your-username/repository-name.git)
2. Open the project in IntelliJ IDEA.
3. Allow Maven to reload and download the required dependencies from the pom.xml file.
4. Navigate to src/test/java/org/example/SESimpleAddTest.java.
5. Right-click the file or class name and select Run 'SESimpleAddTest'.

### Test Results
<img width="874" height="318" alt="image" src="https://github.com/user-attachments/assets/b7fbf851-db13-4df5-8a54-67d0679dd89a" />
