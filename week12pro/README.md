# Library Management System v1.0

SENG 12233 - Week 12 Lab 9
University of Kelaniya

## Student
Name: Tharani
Index Number: SE/2024/039

## Description
A Java Swing Library Management System using
MVC architecture, JDBC, SQLite, and multithreading.

## Features
- Add books, DVDs, and magazines
- Register members
- Borrow and return items
- Search library items
- View loan reports and history
- Persistent SQLite database
- Background import of ten sample books
- Progress bar during import
- Daemon thread for overdue loan checking
- Synchronized access to shared data
- Race condition demonstration

## Architecture
- lms.model: Domain models and Library
- lms.dao: SQLite database access
- lms.controller: Application operations
- lms.gui: Swing user interface
- lms.service: Background workers

## Build
Requires Java 17+ and Maven.

mvn clean package

## Run
java -jar target/library-management-system-1.0.jar

## Overdue Demo
java -Dlms.loan.days=0 -jar target/library-management-system-1.0.jar

## Race Condition Demo
Run lms.RaceDemo from IntelliJ IDEA.

## Screenshot
Add a screenshot to docs/lms-week12.png.

## Thread Diagram
See docs/threads-week12.png.

## Version
v1.0