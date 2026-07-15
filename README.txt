Project Name: Library Management System

Student Name: Gaganpreet Singh
SAP ID: 590014107
Roll Number: 24010110767

Java Version Used: JDK 17
IDE Used: IntelliJ IDEA / Eclipse / VS Code

How to Import into IDE:
1. Open your IDE.
2. Choose Open or Import Project.
3. Select the JavaApplication folder.
4. Wait for Maven dependencies to download.

How to Run the Application:
1. Open LibraryApp.java
2. Run the main() method

Maven Commands:
mvn compile
mvn test
mvn test -Dtest=LibraryServiceTest
mvn test -Dtest=LibraryServiceTest#testAddBook_ValidBook
mvn surefire-report:report

Known Limitations:
1. Data is stored in memory only.
2. No database is used.
3. This is a single-user console-based project.