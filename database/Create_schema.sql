Create Database ClinicManagementDB


/*use the created database */

Use ClinicManagementDB

GO

DROP TABLE IF EXISTS Audit_Log;
DROP TABLE IF EXISTS Prescriptions;
DROP TABLE IF EXISTS Consultations;
DROP TABLE IF EXISTS Appointments;
DROP TABLE IF EXISTS DoctorSchedules;
DROP TABLE IF EXISTS Doctors;
DROP TABLE IF EXISTS Specialities;
DROP TABLE IF EXISTS Patients;
DROP TABLE IF EXISTS Users;
GO


/*Create table users */

CREATE TABLE Users (
    user_id        INT IDENTITY(1,1),
    email          VARCHAR(255) NOT NULL,
    password_hash  VARCHAR(255) NOT NULL,
    full_name      VARCHAR(150) NOT NULL,
    role           VARCHAR(20)  NOT NULL,
    is_active      BIT          NOT NULL DEFAULT 1,
    created_at     DATETIME     NOT NULL DEFAULT GETDATE(),

    CONSTRAINT pk_users PRIMARY KEY (user_id)
);


/*Create table Specialities */

CREATE TABLE Specialities (
    speciality_id    INT IDENTITY(1,1),
    name             VARCHAR(100) NOT NULL,
    years_operating  INT,

    CONSTRAINT pk_specialities PRIMARY KEY (speciality_id)
);

/*Create table Doctors */

CREATE TABLE Doctors (
    doctors_id     INT IDENTITY(1,1),
    user_id        INT         NOT NULL,
    speciality_id  INT         NOT NULL,
    hspca_number   VARCHAR(30) NOT NULL,
    phone          VARCHAR(20),

    CONSTRAINT pk_doctors PRIMARY KEY (doctors_id),

    CONSTRAINT fk_doctors_user_id FOREIGN KEY (user_id) REFERENCES Users (user_id),
    CONSTRAINT fk_doctors_speciality_id FOREIGN KEY (speciality_id) REFERENCES Specialities (speciality_id)
);

/*Create DoctorSchedules */

CREATE TABLE DoctorSchedules (
    schedule_id  INT IDENTITY(1,1),
    doctor_id    INT         NOT NULL,
    day_of_week  VARCHAR(10) NOT NULL,
    start_time   TIME        NOT NULL,
    end_time     TIME        NOT NULL,

    CONSTRAINT pk_doctor_schedules PRIMARY KEY (schedule_id),
    CONSTRAINT fk_schedules_doctor_id FOREIGN KEY (doctor_id) REFERENCES Doctors (doctors_id)
);

/*Create table Patients */

CREATE TABLE Patients (
    patient_id          INT IDENTITY(1,1),
    first_name          VARCHAR(100) NOT NULL,
    last_name           VARCHAR(100) NOT NULL,
    date_of_birth       DATE         NOT NULL,
    gender              VARCHAR(20),
    phone               VARCHAR(20),
    email               VARCHAR(255),
    address             VARCHAR(300),
    medical_aid_scheme  VARCHAR(100),
    medical_aid_number  VARCHAR(50),
    emergency_number    VARCHAR(20),
    created_at          DATETIME     NOT NULL DEFAULT GETDATE(),

    CONSTRAINT pk_patients PRIMARY KEY (patient_id)
);

/*Create table Appointments */

CREATE TABLE Appointments (
    appointment_id  INT IDENTITY(1,1),
    patient_id      INT          NOT NULL,
    doctor_id       INT          NOT NULL,
    booked_by       INT          NOT NULL,
    start_time      DATETIME     NOT NULL,
    end_time        DATETIME     NOT NULL,
    status          VARCHAR(20)  NOT NULL DEFAULT 'Booked',
    reason          VARCHAR(300),

    CONSTRAINT pk_appointments PRIMARY KEY (appointment_id),
    CONSTRAINT fk_appointments_patient_id FOREIGN KEY (patient_id) REFERENCES Patients (patient_id),
    CONSTRAINT fk_appointments_doctor_id FOREIGN KEY (doctor_id) REFERENCES Doctors (doctors_id),
    CONSTRAINT fk_appointments_booked_by FOREIGN KEY (booked_by) REFERENCES Users (user_id)
);

/*Create table Consultations */

CREATE TABLE Consultations (
    consultation_id    INT IDENTITY(1,1),
    appointment_id     INT      NOT NULL,
    doctor_id          INT      NOT NULL,
    symptoms           VARCHAR(1000),
    diagnosis          VARCHAR(500),
    notes              VARCHAR(MAX),
    follow_up_date     DATE,
    consultation_date  DATETIME NOT NULL DEFAULT GETDATE(),

    CONSTRAINT pk_consultations PRIMARY KEY (consultation_id),
    CONSTRAINT fk_consultations_appointment_id FOREIGN KEY (appointment_id) REFERENCES Appointments (appointment_id),
    CONSTRAINT fk_consultations_doctor_id FOREIGN KEY (doctor_id) REFERENCES Doctors (doctors_id)
);

/*Create table Prescriptions */

CREATE TABLE Prescriptions (
    prescription_id  INT IDENTITY(1,1),
    consultation_id  INT          NOT NULL,
    medication       VARCHAR(200) NOT NULL,
    dosage           VARCHAR(100) NOT NULL,
    diagnosis        VARCHAR(500),
    frequency        VARCHAR(100) NOT NULL,
    duration_days    INT          NOT NULL,

    CONSTRAINT pk_prescriptions PRIMARY KEY (prescription_id),
    CONSTRAINT fk_prescriptions_consultation_id FOREIGN KEY (consultation_id) REFERENCES Consultations (consultation_id)
);

/*Create table ]Audit Log */
CREATE TABLE Audit_Log (
    audit_id     INT IDENTITY(1,1),
    user_id      INT         NOT NULL,
    action       VARCHAR(50) NOT NULL,
    entity_type  VARCHAR(50) NOT NULL,
    entity_id    INT,
    logged_at    DATETIME    NOT NULL DEFAULT GETDATE(),

    CONSTRAINT pk_audit_log PRIMARY KEY (audit_id),
    CONSTRAINT fk_audit_log_user_id FOREIGN KEY (user_id) REFERENCES Users (user_id)
);



