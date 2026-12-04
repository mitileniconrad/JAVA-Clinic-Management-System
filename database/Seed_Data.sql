USE  ClinicManagementDB;   
GO

/* -----  Specialities (ids 1-5) -----  */

INSERT INTO dbo.Specialities (name, years_operating) VALUES
 (N'General Practice', 12),
 (N'Paediatrics',       8),
 (N'Gynaecology',      10),
 (N'Dermatology',       6),
 (N'Cardiology',       15);

/* ---- Users (ids 1-7) ---- */
INSERT INTO dbo.Users (email, password_hash, full_name, role, is_active) VALUES
 (N'admin@testclinic.co.za',        N'REPLACE_WITH_BCRYPT_HASH', N'Thandi Mokoena',   N'Admin',        1),  -- 1
 (N'reception1@testclinic.co.za',   N'REPLACE_WITH_BCRYPT_HASH', N'Lerato Dlamini',   N'Receptionist', 1),  -- 2
 (N'reception2@testclinic.co.za',   N'REPLACE_WITH_BCRYPT_HASH', N'Pieter van Wyk',   N'Receptionist', 1),  -- 3
 (N'dr.naidoo@testclinic.co.za',    N'REPLACE_WITH_BCRYPT_HASH', N'Dr Priya Naidoo',  N'Doctor',       1),  -- 4
 (N'dr.khumalo@testclinic.co.za',   N'REPLACE_WITH_BCRYPT_HASH', N'Dr Sipho Khumalo', N'Doctor',       1),  -- 5
 (N'dr.botha@testclinic.co.za',     N'REPLACE_WITH_BCRYPT_HASH', N'Dr Annelie Botha', N'Doctor',       1),  -- 6
 (N'dr.mahlangu@testclinic.co.za',  N'REPLACE_WITH_BCRYPT_HASH', N'Dr Themba Mahlangu', N'Doctor',     1);  -- 7

/*  Doctors (ids 1-4)  */
INSERT INTO dbo.Doctors (user_id, speciality_id, hspca_number, phone) VALUES
 (4, 1, N'MP0100001', N'0115550101'),   -- doctors_id 1: Naidoo, General Practice
 (5, 2, N'MP0100002', N'0115550102'),   -- doctors_id 2: Khumalo, Paediatrics
 (6, 4, N'MP0100003', N'0115550103'),   -- doctors_id 3: Botha, Dermatology
 (7, 5, N'MP0100004', N'0115550104');   -- doctors_id 4: Mahlangu, Cardiology

/*  DoctorSchedules  */

INSERT INTO dbo.DoctorSchedules (doctor_id, day_of_week, start_time, end_time) VALUES
 -- Dr Naidoo: Mon-Fri 08:00-16:00
 (1, N'Monday',    '08:00', '16:00'),
 (1, N'Tuesday',   '08:00', '16:00'),
 (1, N'Wednesday', '08:00', '16:00'),
 (1, N'Thursday',  '08:00', '16:00'),
 (1, N'Friday',    '08:00', '16:00'),

 -- Dr Khumalo: Mon, Wed, Fri 09:00-15:00
 (2, N'Monday',    '09:00', '15:00'),
 (2, N'Wednesday', '09:00', '15:00'),
 (2, N'Friday',    '09:00', '15:00'),

 ---- Dr Botha: Tue, Thu 08:30-14:30, Sat 08:00-12:00 ----
 (3, N'Tuesday',   '08:30', '14:30'),
 (3, N'Thursday',  '08:30', '14:30'),
 (3, N'Saturday',  '08:00', '12:00'),

 ---- Dr Mahlangu: Mon-Thu 10:00-17:00 ----

 (4, N'Monday',    '10:00', '17:00'),
 (4, N'Tuesday',   '10:00', '17:00'),
 (4, N'Wednesday', '10:00', '17:00'),
 (4, N'Thursday',  '10:00', '17:00');

/* ---- Patients (ids 1-10) ---- */

INSERT INTO dbo.Patients
 (first_name, last_name, date_of_birth, gender, phone, email, address,
  medical_aid_scheme, medical_aid_number, emergency_number) VALUES

 (N'Nomvula',  N'Sithole',   '1988-03-14', N'Female', N'0825550201', N'nomvula.sithole@example.com', N'12 Jacaranda Street, Randburg',        N'Discovery Health', N'DH1000201', N'0825550301'),  -- 1
 (N'Johan',    N'Pretorius', '1975-11-02', N'Male',   N'0835550202', N'johan.pretorius@example.com', N'45 Protea Road, Roodepoort',            N'Bonitas',          N'BN2000202', N'0835550302'),  -- 2
 (N'Aisha',    N'Patel',     '2017-06-21', N'Female', N'0845550203', NULL,                           N'8 Acacia Avenue, Sandton',             N'Momentum Health',  N'MH3000203', N'0845550303'),  -- 3 (child)
 (N'Bongani',  N'Zulu',      '1992-09-30', N'Male',   N'0765550204', N'bongani.zulu@example.com',    N'27 Main Road, Soweto',                 NULL,                NULL,         N'0765550304'),  -- 4 (cash)
 (N'Karabo',   N'Molefe',    '2001-01-18', N'Female', N'0715550205', N'karabo.molefe@example.com',   N'3 Oak Lane, Midrand',                  N'GEMS',             N'GM4000205', N'0715550305'),  -- 5
 (N'Sarah',    N'Jacobs',    '1965-07-08', N'Female', N'0825550206', N'sarah.jacobs@example.com',    N'91 Rose Street, Krugersdorp',          N'Discovery Health', N'DH1000206', N'0825550306'),  -- 6
 (N'Mpho',     N'Nkosi',     '2020-12-05', N'Male',   N'0795550207', NULL,                           N'14 Willow Close, Fourways',            N'Bonitas',          N'BN2000207', N'0795550307'),  -- 7 (child)
 (N'David',    N'Ndlovu',    '1980-04-25', N'Male',   N'0735550208', N'david.ndlovu@example.com',     N'60 Church Street, Johannesburg',       N'Medihelp',         N'MD5000208', N'0735550308'),  -- 8
 (N'Fatima',   N'Khan',      '1995-02-11', N'Female', N'0815550209', N'fatima.khan@example.com',     N'22 Sunset Drive, Lenasia',             NULL,                NULL,         N'0815550309'),  -- 9 (cash)
 (N'Willem',   N'Botes',     '1958-10-19', N'Male',   N'0845550210', N'willem.botes@example.com',    N'5 Fig Tree Road, Florida',             N'Momentum Health',  N'MH3000210', N'0845550310');  -- 10




/* ---- Appointments (ids 1-14) ----
   booked_by = receptionist user ids 2 or 3 (or admin 1).
   Past appointments (Nov 2026) are Completed / Not shown / Cancelled;
   upcoming (7-11 Dec 2026) are Booked or Checked In. */



INSERT INTO dbo.Appointments (patient_id, doctor_id, booked_by, start_time, end_time, status, reason) VALUES
 (1,  1, 2, '2026-11-16 09:00', '2026-11-16 09:30', N'Completed',  N'Persistent cough and fever'),            --appointment 1
 (2,  1, 2, '2026-11-17 10:00', '2026-11-17 10:30', N'Completed',  N'Blood pressure check-up'),               --appointment 2
 (3,  2, 3, '2026-11-18 09:30', '2026-11-18 10:00', N'Completed',  N'Child ear pain'),                        --appointment 3
 (4,  1, 3, '2026-11-19 11:00', '2026-11-19 11:30', N'No-Show',    N'Lower back pain'),                       --appointment 4
 (5,  3, 2, '2026-11-19 09:00', '2026-11-19 09:30', N'Completed',  N'Skin rash'),                             --appointment 5
 (6,  4, 2, '2026-11-23 10:30', '2026-11-23 11:15', N'Completed',  N'Chest tightness follow-up'),             --appointment 6
 (7,  2, 3, '2026-11-25 10:00', '2026-11-25 10:30', N'Cancelled',  N'Vaccination'),                           --appointment 7
 (8,  1, 2, '2026-11-26 14:00', '2026-11-26 14:30', N'Completed',  N'Flu symptoms'),                          --appointment 8
 (9,  3, 3, '2026-11-28 08:30', '2026-11-28 09:00', N'Completed',  N'Acne treatment review'),                 --appointment 9
 (9,  3, 3, '2026-11-28 08:30', '2026-11-28 09:00', N'Completed',  N'Acne treatment review'),                 --appointment 9
 (10, 4, 2, '2026-12-01 11:00', '2026-12-01 11:45', N'Completed',  N'Hypertension review'),                   --appointment 10
 (1,  1, 2, '2026-12-07 09:00', '2026-12-07 09:30', N'Booked',     N'Follow-up after cough treatment'),       --appointment 11
 (3,  2, 3, '2026-12-07 10:00', '2026-12-07 10:30', N'Booked',     N'Ear infection follow-up'),               --appointment 12
 (6,  4, 2, '2026-12-08 10:30', '2026-12-08 11:15', N'Checked In', N'Cardiology follow-up'),                  --appointment 13
 (5,  3, 3, '2026-12-10 09:00', '2026-12-10 09:30', N'Booked',     N'Skin rash review');                      --appointment 14

/* ------ Consultations (ids 1-8) -------
   One per Completed appointment. doctor_id matches the appointment's doctor. */

INSERT INTO dbo.Consultations
 (appointment_id, doctor_id, symptoms, diagnosis, notes, follow_up_date, consultation_date) VALUES
 (1,  1, N'Cough for 10 days, fever, tiredness',      N'Acute bronchitis',            N'Chest clear on one side, mild wheeze on the other. Rest and fluids advised.', '2026-12-07', '2026-11-16 09:20'),  -- 1
 (2,  1, N'Occasional headaches, routine check',      N'Mild hypertension',           N'BP 148/92. Lifestyle advice given. Recheck in 4 weeks.',                      '2026-12-15', '2026-11-17 10:25'),  -- 2
 (3,  2, N'Ear pain, irritability, mild fever',       N'Acute otitis media',          N'Left ear red and bulging. Treatment started.',                                '2026-12-07', '2026-11-18 09:55'),  -- 3
 (5,  3, N'Itchy red rash on forearms',               N'Contact dermatitis',          N'Likely reaction to new detergent. Avoid trigger.',                            '2026-12-10', '2026-11-19 09:25'),  -- 4
 (6,  4, N'Chest tightness on exertion',              N'Stable angina (under review)',N'ECG normal at rest. Stress test arranged.',                                   '2026-12-08', '2026-11-23 11:10'),  -- 5
 (8,  1, N'Sore throat, body aches, runny nose',      N'Viral influenza',             N'No antibiotics needed. Rest and fluids.',                                     NULL,         '2026-11-26 14:25'),  -- 6
 (9,  3, N'Persistent acne on face and back',         N'Moderate acne vulgaris',      N'Topical treatment continued. Review in 6 weeks.',                             '2027-01-09', '2026-11-28 08:55'),  -- 7
 (10, 4, N'Routine hypertension review, no symptoms', N'Essential hypertension',      N'BP controlled on current medication. Continue treatment.',                    '2027-03-01', '2026-12-01 11:40');  -- 8

/* ------- Prescriptions --------
   consultation_id refers to the Consultations ids above (1-8). */

INSERT INTO dbo.Prescriptions (consultation_id, medication, dosage, diagnosis, frequency, duration_days) VALUES
 (1, N'Amoxicillin 500mg',            N'1 capsule',        N'Acute bronchitis',     N'3 times a day',            7),
 (1, N'Paracetamol 500mg',            N'2 tablets',        N'Acute bronchitis',     N'Every 6 hours if needed',  5),
 (2, N'Amlodipine 5mg',               N'1 tablet',         N'Mild hypertension',    N'Once a day (morning)',    28),
 (3, N'Amoxicillin suspension 250mg', N'5 ml',             N'Acute otitis media',   N'3 times a day',            7),
 (3, N'Paracetamol syrup 120mg/5ml',  N'5 ml',             N'Acute otitis media',   N'Every 6 hours if needed',  3),
 (4, N'Hydrocortisone cream 1%',      N'Thin layer',       N'Contact dermatitis',   N'Twice a day',             10),
 (5, N'Aspirin 100mg',                N'1 tablet',         N'Stable angina',        N'Once a day',              30),
 (5, N'Bisoprolol 2.5mg',             N'1 tablet',         N'Stable angina',        N'Once a day',              30),
 (6, N'Paracetamol 500mg',            N'2 tablets',        N'Viral influenza',      N'Every 6 hours if needed',  5),
 (7, N'Adapalene gel 0.1%',           N'Thin layer',       N'Moderate acne vulgaris', N'Once a day at night',   42),
 (8, N'Amlodipine 10mg',              N'1 tablet',         N'Essential hypertension', N'Once a day (morning)',  90);

/* ----- Audit_Log ----- */


INSERT INTO dbo.Audit_Log (user_id, action, entity_type, entity_id, logged_at) VALUES
 (1, N'LOGIN',  N'User',         1,  '2026-11-16 07:45'),
 (2, N'LOGIN',  N'User',         2,  '2026-11-16 07:50'),
 (2, N'CREATE', N'Appointment',  1,  '2026-11-13 15:10'),
 (4, N'VIEW',   N'Patient',      1,  '2026-11-16 09:05'),
 (4, N'CREATE', N'Consultation', 1,  '2026-11-16 09:20'),
 (4, N'CREATE', N'Prescription', 1,  '2026-11-16 09:22'),
 (3, N'CREATE', N'Appointment',  4,  '2026-11-18 16:00'),
 (2, N'UPDATE', N'Appointment',  7,  '2026-11-24 10:15'),
 (5, N'VIEW',   N'Patient',      3,  '2026-11-18 09:35'),
 (6, N'UPDATE', N'Patient',      5,  '2026-11-19 09:28'),
 (2, N'UPDATE', N'Appointment',  13, '2026-12-08 10:20'),
 (1, N'CREATE', N'User',         7,  '2026-11-02 13:00');
