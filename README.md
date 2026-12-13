# FIS Alpine Skiing Management System

## Project Overview

The FIS Alpine Skiing Management System is a database-driven application designed to manage alpine skiing competitions, athletes, teams, nations, and race results.

The system provides comprehensive competition management, from athlete registration and start list generation to race timing, final results, and season rankings.

This project was developed as part of the Database Systems course at the Faculty of Electrical Engineering, University of Banja Luka.

## Key Features

### Athlete and Team Management
- Management of athletes, nations, and teams
- Athlete registration using unique FIS codes
- Management of personal and competition-related information

### Competition Management
- Management of seasons, competitions, and skiing disciplines
- Management of competition venues and ski courses
- Individual and team registrations
- Race and run scheduling
- Start list generation and bib number assignment

### Timing and Results
- Recording of intermediate and final run times
- Management of individual run results
- Final race rankings and FIS points
- Support for different race statuses, including disqualification (DSQ), did not finish (DNF), and did not start (DNS)

### Statistics and Reporting
- Overall season standings
- Nation rankings
- Discipline-specific rankings
- Gender-based filtering
- Historical competition and race results

### Data Management
- Creating, reading, updating, and deleting records (CRUD)
- Management of athletes, competitions, seasons, ski courses, and results
- Relational database design and implementation
- Database-level business logic

## Technologies Used

- **Java** – Application development
- **SQL** – Database implementation and data management
- **Maven** – Dependency management and build automation
- **Relational Database** – Structured data storage and relationships

## Database Design

The database is designed to represent the relationships between athletes, nations, teams, competitions, races, runs, registrations, and results.

The relational model supports competition management, data integrity, and advanced statistical reporting.

### Conceptual Database Model

![Conceptual Database Model](konceptualni_model.png)

## Project Structure

| File / Directory | Description |
|---|---|
| `01_tabele.sql` | Database schema and table definitions |
| `02_podaci.sql` | Initial database data |
| `03_logika.sql` | Database business logic |
| `fis/` | Java application |
| `fis/src/` | Application source code |
| `fis/pom.xml` | Maven project configuration |
| `konceptualni_model.png` | Conceptual database model |
| `specifikacija.docx` | Project requirements and specification |
| `Alpsko_skijanje_Jelica_Vucic_1182_22.docx` | Project documentation |

## Technologies Used

- **Java** – Application development
- **MySQL** – Relational database management

## Author

**Jelica Vučić**

Faculty of Electrical Engineering

University of Banja Luka

Database Systems — Academic Year 2025/2026

---

Developed as an academic project with a focus on relational database design, application development, and sports competition management.
