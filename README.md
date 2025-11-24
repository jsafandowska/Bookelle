📌 README.md — Bookelle Appointment & Feedback Platform
📖 Overview

Bookelle is a complete backend platform for managing beauty & clinic appointments, employees, customers and feedback.
The system supports CSV import of people, appointment scheduling, real-time event publishing to Kafka, and indexing appointment history in Elasticsearch.

The architecture follows clean modular boundaries, uses transactional domain services, and implements full security with login-attempt lockout.

🚀 Tech Stack

Java 17

Spring Boot 3

Spring Security (custom auth + account lockout)

Spring Data JPA / Hibernate

Spring Kafka

Redis (Spring Session + Redisson client)

MySQL

Elasticsearch

Docker & Docker Compose

Liquibase for DB migrations


🧱 Domain Modules
1️⃣ Person / Import Module

CSV import using asynchronous executor.

Import is tracked by ImportStatus, available via REST.

People are typed (EMPLOYEE, CLIENT, etc.)

Liquibase initializes base dataset.

Key classes: ImportService | ImportStatusFacade |PersonService

<img width="1398" height="802" alt="import" src="https://github.com/user-attachments/assets/264a46b2-54a8-4d33-8c76-12c67b1b122c" />

2️⃣ Appointment Module

Creates and manages appointments for clients & services.

Each successful create/update generates an AppointmentEvent.

Events are published asynchronously to Kafka → appointments topic.

Two Elasticsearch indices: appointments (current state) | appointments-history (full change log)

Key classes: AppointmentService | ElasticsearchIndexer | AppointmentEvent record

<img width="1912" height="875" alt="Zrzut ekranu 2025-11-22 131331" src="https://github.com/user-attachments/assets/874de552-db4d-4507-861f-5a4b215cfc4a" />
<img width="1897" height="695" alt="Zrzut ekranu 2025-11-22 131249" src="https://github.com/user-attachments/assets/8e637ee3-122d-422d-898a-661f50e5e587" />
<img width="1387" height="863" alt="Zrzut ekranu 2025-11-22 130422" src="https://github.com/user-attachments/assets/39b0ae9e-e90c-46e5-b379-6bb92a24ef16" />

3️⃣ Feedback Module

Clients can submit feedback for a specific service.

Published to Kafka (feedback topic).

Stored in MySQL with relations to appointment & client.

Key class: FeedbackService

4️⃣ Salon Management Module

Handles: Clinics | Employees | Service types | Relations between them

Key class: SalonManagementService

🔐 Security

System includes a custom login security flow:

✔ Custom UserDetailsService

Loads UserAccount from database.

Converts roles into Spring Security authorities.

Logs debug info for each login attempt.

✔ Login attempt tracking

After 5 failed attempts → account is locked for configurable time
✔ Custom AuthenticationFailure listener

MyAuthFailureListener intercepts failed logins and triggers
handleFailedLogin() in the service.

<img width="1757" height="46" alt="Zrzut ekranu 2025-11-24 121547" src="https://github.com/user-attachments/assets/140f25b2-bbd7-415b-b907-955b79c9c8c6" />

📍 Summary

Bookelle is a production-like backend system built as a learning project.
It demonstrates my experience with:

event-driven communication (Kafka)

search engines (Elasticsearch)

distributed session storage (Redis)

DB migrations (Liquibase)

domain services and facades

full authentication flow with account lockout

Dockerized micro-stack


                                                            ▶️  How to run project?


                                                           docker-compose up --build

<img width="1028" height="628" alt="Zrzut ekranu 2025-11-24 125534" src="https://github.com/user-attachments/assets/97db2420-9303-4447-941e-c471e56c740b" />
