# Gym Management System

A Java-based Gym Management System using Hibernate and Maven.

## Features
- Manage Trainers and Members.
- Assign Workout Plans and Memberships.
- Track Payments.
- Execute HQL Queries to fetch relevant gym statistics (e.g. Active members, Trainer's member count, Total revenue).

## Technologies Used
- Java 17
- Hibernate
- Maven
- MySQL Database

## Setup Instructions
1. Clone this repository.
2. Update your MySQL database credentials in `src/main/resources/hibernate.cfg.xml`.
3. Run the following Maven commands to compile and execute:
   ```bash
   mvn clean compile
   mvn exec:java -Dexec.mainClass="org.vikas.Main"
   ```
