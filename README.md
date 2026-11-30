# Language School – Course Management Application

[English](README.md) | [Srpski](README.sr.md)

## About the project

A Java desktop application developed for the Databases 2 course during my Information Technology studies at the University of Novi Sad. The project focuses on managing language school students and course enrolments using a relational database and JPA.

## Features

- Add and delete students.
- Enrol students in courses and check for duplicate enrolments.
- View students enrolled in a selected course.
- Map database entities and relationships using JPA.
- Use JPQL queries and transactions for database operations.

## Technologies

Java 21, Swing, JPA 2.2, Hibernate, Oracle Database, Eclipse.

## Project structure

| Package | Purpose |
| --- | --- |
| model | JPA entities for courses, students, instructors, levels, enrolments and assessments |
| crud | Database operations and queries |
| gui | Swing windows and dialogs |
| utils | EntityManager configuration |
| main | Console example for listing course participants |

## Running the application

1. Clone the repository.
2. Import the existing Java project into Eclipse using JDK 21.
3. Configure the Hibernate/JPA 2.2 libraries and Oracle JDBC driver in the project build path.
4. Prepare an Oracle database with the tables and data required by the JPA entities. The original project used a university database; a standalone database setup script is not included.
5. Set the environment variables DB_URL, DB_USER and DB_PASSWORD in the Eclipse Run Configuration (Environment tab). Use your own database credentials. Example URL: `jdbc:oracle:thin:@localhost:1521/FREEPDB1`.
6. Run `gui.GlavniProzor` as a Java application.

The original user interface is in Serbian. The database connection requires a compatible Oracle schema.

## Application screenshots

These screenshots were taken while the original university database was available. Other students' names have been redacted.

### Main menu

![Main menu](images/main-window.png)

### Add student

![Add student](images/add-student.png)

### Delete student

![Delete student](images/delete-student.png)

### Course enrolment

![Course enrolment](images/enrolment.png)

### Course selection

![Course selection](images/course-selection.png)

### Course participants

![Course participants](images/course-students.png)

## Author

Lazar Ristivojević – Information Technology student

[LinkedIn](https://www.linkedin.com/in/lazar-ristivojevic-968675338/)
