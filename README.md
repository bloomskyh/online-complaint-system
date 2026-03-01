1. Project Title

Online Complaint Registration and Tracking System

2. Project Description

This project is a web-based application developed using Java Servlets, JSP, MySQL, HTML, CSS, and JavaScript. The main objective of this system is to allow users to register complaints online and track their status, while enabling the administrator to manage and resolve complaints efficiently.

The system ensures proper session handling, prevents duplicate complaint submissions, and maintains a structured complaint lifecycle (Pending → In Progress → Resolved / Rejected).

3. Technologies Used

Frontend: HTML, CSS , JavaScript

Backend: Java Servlets, JSP

Database: MySQL

Server: Apache Tomcat

Connectivity: JDBC

4. Folder Structure

The project folder contains the following:

userSignup.jsp – User registration page

userLogin.jsp – User login page

userDashboard.jsp - Navigation page for tracking and registration

complaint.html – Complaint registration form

track.html – Manual complaint tracking page

myComplaints.jsp – Displays all complaints submitted by the logged-in user

adminLogin.html – Admin login page

dashboard.jsp – Admin dashboard (Pending complaints)

adminHistory.jsp – Displays resolved and rejected complaints

style.css – Common styling file for all pages (glass theme, animations, hover effects)

/images
bg.jpg

WEB-INF/classes

DBConnection.java – Establishes database connection using JDBC

UserSignupServlet.java – Handles user registration and password validation

UserLoginServlet.java – Handles user login and session creation

UserLogoutServlet.java – Handles user logout and session invalidation

RegisterComplaintServlet.java – Handles complaint submission and duplicate checking

TrackComplaintServlet.java – Handles manual complaint tracking

UserComplaintsServlet.java – Displays complaints of logged-in user

AdminDashboardServlet.java - Pending compplaints list

AdminLoginServlet.java – Handles admin login

AdminLogoutServlet.java – Handles admin logout

UpdateStatusServlet.java – Updates complaint status and remarks

AdminHistoryServlet.java – Fetches resolved and rejected complaints

/WEB-INF

web.xml – Contains servlet mappings and configuration

/WEB-INF/lib

mysql-connector-j-9.3.0.jar 

5. Database Setup Instructions

Step 1: Open MySQL Command Line 

Step 2: Create Database

CREATE DATABASE complaintdb;
USE complaintdb;


Step 3: Create Users Table

CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL
);


Step 4: Create Admin Table

CREATE TABLE admin (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(100) NOT NULL
);


Step 5: Insert Default Admin Credentials

INSERT INTO admin (username, password)
VALUES ('admin', 'Admin@123');


Step 6: Create Complaints Table

CREATE TABLE complaints (
    complaint_id VARCHAR(20) PRIMARY KEY,
    user_id INT,
    category VARCHAR(50) NOT NULL,
    description TEXT NOT NULL,
    status VARCHAR(20) DEFAULT 'Pending',
    remarks TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

6. How to Run the Project

Install JDK 17th version

Install Apache Tomcat 10.x 

Install MySQL Server.

Place the project folder inside the webapps directory of Tomcat.

Add MySQL Connector JAR file inside WEB-INF/lib.

Compile all servlet files and place .class files inside WEB-INF/classes.

Start Tomcat server.

Open browser and type:

For User:

http://localhost:8080/OnlineComplaintSystem/userLogin.jsp


For Admin:

http://localhost:8080/OnlineComplaintSystem/adminLogin.html

7. Default Credentials

Admin Login:
Username: admin
Password: admin123

Users must register using Signup page before logging in.

8. Features Implemented

User registration with strong password validation

User login with session handling

Complaint registration with unique Complaint ID generation

Duplicate complaint prevention

Manual complaint tracking using Complaint ID

My Complaints page (automatic complaint listing)

Admin dashboard for complaint management

Complaint status update with remarks

History page for resolved and rejected complaints

Proper session validation for both user and admin

Modern glass-themed UI with animations

9. Security Measures

PreparedStatement used to prevent SQL injection

Session-based authentication

Duplicate complaint prevention logic

Role-based access control (User / Admin)

Password strength validation

10. Conclusion

This project successfully demonstrates the integration of front-end and back-end technologies using Java Servlets and MySQL. It provides a structured workflow for complaint handling and ensures proper validation, session management, and database integrity.

The system is fully functional and meets all the assignment requirements.