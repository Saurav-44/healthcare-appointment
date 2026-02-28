# 🏥 Healthcare Appointment Management System

A **Spring Boot REST API** for managing healthcare appointments, doctors, patients, medical records, and time slots with **JWT Authentication** and **OAuth2 login support**.

This project provides a secure backend system that allows patients to book appointments, doctors to manage schedules, and administrators to monitor healthcare operations efficiently.

---

## 📌 Project Overview

The **Healthcare Appointment System** is a backend application built using **Spring Boot** that enables:

* Patient registration & authentication
* Doctor management
* Appointment booking & tracking
* Medical record management
* Secure authentication using JWT & OAuth2
* Role-based authorization

The system follows a **layered architecture** with Controller → Service → Repository → Database separation.

---

## 🚀 Features

### 👤 Authentication & Security

* JWT-based authentication
* OAuth2 login support
* Role-based access control (RBAC)
* Secure API endpoints
* Custom user details service

### 🧑‍⚕️ Doctor Management

* Add & manage doctors
* Doctor specialization handling
* Availability scheduling

### 🧑 Patient Management

* Register patients
* Maintain patient profiles
* Track patient records

### 📅 Appointment System

* Book appointments
* Appointment status tracking
* Reassign doctors
* Time slot management

### 📄 Medical Records

* Store patient medical history
* Manage healthcare records securely

### 📊 Analytics (DTO Responses)

* Blood group statistics
* Doctor specialization counts
* Patient record statistics

---

## 🔐 Security Implementation

* JWT Authentication Filter
* Custom UserDetailsService
* OAuth2 Success Handler
* Role Types:

  * ADMIN
  * DOCTOR
  * PATIENT


## 🛠️ Tech Stack

| Category       | Technology                     |
| -------------- | ------------------------------ |
| Backend        | Spring Boot                    |
| Language       | Java                           |
| Security       | Spring Security + JWT + OAuth2 |
| Database       | JPA / Hibernate                |
| Build Tool     | Maven                          |
| API Type       | RESTful APIs                   |
| Authentication | JWT Token                      |
| Architecture   | Layered Architecture           |

---

## 📂 Project Structure

```
src/main/java/com/medibook/healthcare_appointment
│
├── controller        → REST Controllers
├── service           → Business Logic
│   └── Impl
├── repository        → JPA Repositories
├── model             → Entity Classes
├── Dto               → Request & Response DTOs
├── enums             → Enum Types
├── security          → JWT & OAuth2 Config
├── config            → App Configuration
└── error             → Global Exception Handling




