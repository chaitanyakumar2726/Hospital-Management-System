🏥 Hospital Management System – Billing Module

A Spring Boot–based Billing Module that handles patient billing, calculates charges, and provides REST APIs for easy integration with any front-end application.
This project demonstrates backend development skills suitable for full-stack developer and Java backend developer roles.

🚀 Features

✔ Create a patient bill
✔ Auto-calculate total amount
✔ View all bills
✔ View bill by ID
✔ Delete bill
✔ H2 in-memory database
✔ REST API using Spring Boot

📌 Tech Stack
Layer	Technology
Backend	Java 17+, Spring Boot
Database	H2 (in-memory)
Build Tool	Maven
IDE	VS Code / IntelliJ
API Format	JSON / REST
📁 Project Structure
src
 └── main
     ├── java
     │   └── com.hms
     │       ├── controller
     │       │     └── BillController.java
     │       ├── model
     │       │     └── Bill.java
     │       ├── service
     │       │     └── BillService.java
     │       └── repository
     │             └── BillRepository.java
     └── resources
         ├── application.properties
         └── data.sql

⚙️ Installation & Setup
1️⃣ Clone the Repository
git clone https://github.com/your-username/hms-billing-module.git
cd hms-billing-module

2️⃣ Build & Run the Application
mvn spring-boot:run

3️⃣ Access H2 Database Console

Open browser:

http://localhost:8080/h2-console


JDBC URL:

jdbc:h2:mem:hmsdb

🧪 API Endpoints
Create Bill
POST /api/bills


Request Body:

{
  "patientId": 1,
  "consultationFee": 100,
  "labCharges": 50,
  "medicineCharges": 20,
  "billDate": "2025-12-01"
}

Get All Bills
GET /api/bills

Get Bill by ID
GET /api/bills/{id}

Delete Bill
DELETE /api/bills/{id}

📦 Sample Bill Entry (data.sql)
INSERT INTO BILL (patient_id, consultation_fee, lab_charges, medicine_charges, bill_date)
VALUES (1, 100.0, 50.0, 20.0, '2025-12-01');

🎯 Highlights for Recruiters

This project demonstrates:

Clean layered architecture

RESTful API development

Spring Boot expertise

JPA and database management

Real-time billing logic

Great for showcasing backend/full-stack developer skills.

🤝 Contributing

Feel free to fork this repository and add new modules (Appointments, Patient Management, Admin Dashboard, etc.)
