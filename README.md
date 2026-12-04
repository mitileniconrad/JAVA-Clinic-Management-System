# Clinic Management System

A web application that helps small clinics and private practices manage patients, doctor schedules, appointments and consultation records in one place.

Built first as a portfolio project, with an improved version planned for local doctors.

**Author:** Conrad Hlulani Mitileni
**Status:** In development (November to December 2026)

**Note:** Only made-up test data is used. No real patient information is stored until the system meets POPIA requirements.

---

## The problem

Small practices often run on paper files, spreadsheets, diaries and WhatsApp messages. This system targets the main problems that causes, in priority order:

| Priority | Problem | How the system solves it |
| --- | --- | --- |
| 1: Critical | Everyone sees everything | Login with roles (admin, doctor, receptionist) limits what each person can see and do |
| 2: Critical | No record of who accessed what | An audit log records who viewed or changed a patient record, and when |
| 3: High | Double bookings | The system checks the doctor's schedule and refuses a clashing appointment |
| 4: High | No record of medicine allocation | Prescriptions record the medication, dosage and duration against the consultation |
| 5: Medium | Slow access to patient history | One record per patient with details, medical aid information and every past consultation |
| 6: Medium | Missed appointments | Appointment statuses (booked, checked in, completed, cancelled, no-show) make no-shows visible |
| 7: Low | Poor resource management | Planned for the product version: stock and equipment tracking |

## Features

### Portfolio version
- Login with roles (admin, doctor, receptionist)
- Patient records
- Doctors and their schedules
- Appointment booking with no double-booking
- Consultation notes and prescriptions
- Audit log

### Product version (later)
- Invoices and payments
- Appointment reminders by SMS or WhatsApp
- Reports (daily bookings, no-shows)
- Medical aid claims
- Resource and stock management (PPE, medicine, ambulances, equipment)
- Hosting for real practices

## Tech stack

| Layer | Technology |
| --- | --- |
| Back end | Java 17+ with Spring Boot (REST APIs) |
| Security | Spring Security (login, password hashing, roles) |
| Data access | Spring Data JPA (Hibernate) |
| Database | SQL Server (Azure SQL when hosted) |
| Front end | Java |
| Build and tests | Maven and JUnit |
| Version control | Git and GitHub |
| Hosting (later) | Azure App Service and Azure SQL, front end on Firebase Hosting |

## Architecture

```
Front end  --HTTP/JSON-->  Spring Boot REST API  --JPA/Hibernate-->  SQL Server / Azure SQL
```

The front end talks to the Spring Boot REST API, which handles authentication, business rules (such as double-booking checks) and all database access.

## Database design

The database has nine tables.

![Entity Relationship Diagram](documents/erd.png)

### Tables and columns

**Users**: login accounts with a role.
`user_id` (PK), `email`, `password_hash`, `full_name`, `role`, `is_active`, `created_at`

**Specialities**: medical specialities, such as general practice.
`speciality_id` (PK), `name`, `years_operating`

**Doctors**: doctor profiles, linked to a user and a speciality.
`doctors_id` (PK), `user_id` (FK), `speciality_id` (FK), `hspca_number`, `phone`

**DoctorSchedules**: the days and hours each doctor works.
`schedule_id` (PK), `doctor_id` (FK), `day_of_week`, `start_time`, `end_time`

**Patients**: patient details, medical aid information and emergency contact.
`patient_id` (PK), `first_name`, `last_name`, `date_of_birth`, `gender`, `phone`, `email`, `address`, `medical_aid_scheme`, `medical_aid_number`, `emergency_number`, `created_at`

**Appointments**: a patient booked with a doctor at a set time, with a status.
`appointment_id` (PK), `patient_id` (FK), `doctor_id` (FK), `booked_by` (FK to Users), `start_time`, `end_time`, `status`, `reason`

**Consultations**: notes and diagnosis from an appointment.
`consultation_id` (PK), `appointment_id` (FK), `doctor_id` (FK), `symptoms`, `diagnosis`, `notes`, `follow_up_date`, `consultation_date`

**Prescriptions**: medication issued during a consultation.
`prescription_id` (PK), `consultation_id` (FK), `medication`, `dosage`, `diagnosis`, `frequency`, `duration_days`

**Audit_Log**: who viewed or changed which record, and when.
`audit_id` (PK), `user_id` (FK), `action`, `entity_type`, `entity_id`, `logged_at`

### Key relationships
- A user **has a profile** as a doctor (one user, at most one doctor profile).
- A speciality **has** many doctors.
- A doctor **works** many schedule entries and **sees** many appointments.
- A patient **books** many appointments, and each appointment records which user booked it.
- An appointment **results in** at most one consultation.
- A consultation **issues** many prescriptions.
- A user **performs** many audit log entries.

## Project structure

```
clinic-management/
├── backend/          # Spring Boot REST API
├── frontend/         # Front end
├── database/         # SQL Server schema and test data
├── documents/
│   └── erd.png       # Entity relationship diagram
└── README.md
```

## Screenshots

_Screenshots will be added here._

## Project phases

| Phase | Dates | Deliverables |
| --- | --- | --- |
| 1. Analysis and design | 30 Nov to 4 Dec | Project plan and ERD |
| 2. Database and core | 4 to 6 Dec | SQL Server schema with test data, Spring Boot project, login and roles, patients and doctors |
| 3. Appointments and consultations | 7 to 11 Dec | Doctor schedules, double-booking checks, consultation notes, prescriptions, audit log |
| 4. Polish and documentation | 12 to 13 Dec | README with screenshots, ERD in the repo, clean commit history, public repo |

If time runs short, prescriptions move from the portfolio version to the product version.

## License

To be decided.
