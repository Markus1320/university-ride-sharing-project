# SEP-Drive (Uber-Clone)

This repository contains a ride-sharing web application developed during the "Software Development and Programming" (SEP) course at [Name deiner Uni]. The project was a group effort over one semester, following official requirements and concluding with a technical oral examination.

## Project Context
The goal was to build a functional platform for ride-sharing. We focused on a clean separation between a Java/Spring Boot backend and an Angular frontend, using Docker for consistent environments.

## My Contributions (Frontend Focus)
As part of the frontend team, I was responsible for the following modules and features:

* **Authentication:** Implemented the entire Login and Registration flow, including client-side validation and session handling.
* **User Profiles:** Developed the profile management views where users and drivers can manage their personal data.
* **Real-time Chat:** Built the communication bridge between drivers and passengers to coordinate pickups.
* **Dashboard & Statistics:** Implemented data visualization for user statistics, providing insights into ride history and performance.
* **Oral Defense:** Successfully presented and defended the frontend architecture and my code contributions during the final examination.

## Technical Stack
* **Frontend:** Angular 17+, TypeScript
* **Backend:** Java 21, Spring Boot
* **Infrastructure:** Docker, Docker Compose, MySQL

---

## Setup & Execution

### Full Stack (Docker)
The easiest way to run the whole system:
docker compose build
docker compose up


* **Frontend:** `http://localhost:4200`
* **Backend API:** `http://localhost:8080`

### Manual Backend Setup
cd backend/
mvn clean package -DskipTests
docker compose up -d
java -jar target/backend-0.0.1-SNAPSHOT.jar

### Manual Frontend Setup
cd frontend/SEP-Drive
npm install
ng serve --open

### Group Members
Developed by Group O. Full commit history is preserved to show individual contributions.

### License
MIT License
