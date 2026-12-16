CampusFix
University Complaint Management System
CampusFix is a Java desktop application designed to streamline the submission, tracking, and management of university campus complaints. It provides separate interfaces for students and administrators, allowing complaints to be submitted, reviewed, updated, and monitored through a centralized system.

Table of Contents
- Key Features
- Technology Stack
- System Requirements
- Getting Started
- Default Administrator Account
- Application Workflow
- Data Storage
- Project Structure
- Object-Oriented Programming Concepts
- Important Notes

Key Features
Student Module

- Student registration with account validation.
- Secure login using password-hash verification.
- Student dashboard with complaint statistics and recent submissions.
- Submit complaints with a title, category, location, description, priority, and optional image.
- View personal complaints and their current status.
- Cancel a complaint only while it is in the Pending state.
- View complaint details, administrator remarks, expected completion date, and status timeline.
- Submit a star rating and written feedback for a resolved complaint.
- Reset a student password after validating the registered username and email.
- View and update profile information.

Administrator Module

- Dedicated administrator login and dashboard.
- Overview of registered students, total complaints, complaint statuses, priorities, overdue complaints, and average feedback rating.
- View and manage submitted complaints.
- Search complaints and filter them by status, category, and priority.
- View complaint details, including attached images and status history.
- Update complaint status, provide remarks, and set an expected completion date.
- Mark complaints as In Progress, Resolved, or Rejected.
- Receive an overdue-complaint alert when the administrator dashboard opens.
- View student records.
- View dashboard reports and export a text report.
Technology Stack
Area	Technology
Programming Language	Java
Desktop GUI	Java Swing
IDE / Project Format	Apache NetBeans, Ant-based Java project
Build System	Apache Ant
Data Persistence	Java Object Serialization
Data Structures	ArrayList and Generics
Password Hashing	SHA-256
File Operations	Java I/O and NIO
The project uses Java's standard libraries and does not require additional third-party dependencies.
System Requirements
- JDK 8 or later.
- Apache NetBeans IDE (recommended).
- Windows, Linux, or macOS.
A Java runtime environment compatible with the project's JDK version is required to compile and run the application.
Getting Started
Option 1: Run in Apache NetBeans

1. Clone or download this repository.
2. Extract the downloaded ZIP file, if applicable.
3. Open Apache NetBeans.
4. Select File → Open Project.
5. Browse to and select the CampusFix project directory.
6. Wait for NetBeans to load the project.
7. Run the project using Run Project or press F6.
Main class: campusfix.main.Main
Option 2: Run on Windows without NetBeans

1. Install JDK 8 or later.
2. Open the CampusFix project directory.
3. Double-click run.bat, or execute it from Command Prompt:
run.bat
Option 3: Run on Linux or macOS without NetBeans

1. Install JDK 8 or later.
2. Open a terminal in the CampusFix project directory.
3. Make the script executable:
chmod +x run.sh
4. Run the application:
./run.sh
Default Administrator Account
The application creates a predefined administrator account if one does not already exist.
Field	Demo Credential
Username	admin
Password	admin123
Students can create an account through the registration option on the login screen.
Security notice: These are demonstration credentials included for academic evaluation. They should be changed before any real-world deployment. SHA-256 hashing is used for password verification, but this project is an academic application and is not a production-ready authentication system.

Application Workflow

1. The user opens CampusFix and signs in as an administrator or registers/logs in as a student.
2. A student submits a complaint with the required details and may attach an image.
3. The application assigns a complaint ID and initially sets its status to Pending.
4. The administrator reviews the complaint, updates its status, adds remarks, and may specify an expected completion date.
5. The student checks the complaint status and its timeline from the student dashboard.
6. Once a complaint is resolved, the student can submit a rating and feedback.
7. The administrator can review complaint statistics and export a text report.

Data Storage
CampusFix stores application records locally in a data/ directory relative to the application's working directory.
File / Directory	Purpose
data/users.dat	Serialized user and account records
data/complaints.dat	Serialized complaint records
data/images/	Images attached to complaints
data/reports/	Exported text reports
The application creates the required data and image directories when it starts. Data files are generated as records are saved.

Important: Keep the data/ directory if you want to retain application records between runs. Do not upload real user information, private complaint descriptions, or personal attachments to a public repository.
Project Structure
CampusFix/
├── src/
│   └── campusfix/
│       ├── gui/                  # Swing windows, dashboards, dialogs, and UI theme
│       ├── main/                 # Application entry point
│       ├── manager/              # User, complaint, dashboard, and file-management logic
│       └── model/                # User, Student, Admin, and Complaint classes
├── data/
│   └── images/                   # Runtime storage for complaint attachments
├── nbproject/                    # NetBeans project configuration
├── build.xml                     # Apache Ant build configuration
├── run.bat                       # Windows launcher
├── run.sh                        # Linux/macOS launcher
├── .gitignore                    # Excludes generated build/private files
└── README.md                     # Project documentation
Object-Oriented Programming Concepts
The project demonstrates the following OOP concepts:
1. Encapsulation

Model data is stored in private fields. Access to user and complaint information is provided through methods, while complaint status changes are handled through dedicated update methods.
2. Inheritance

Student and Admin extend the abstract User class and reuse its common user properties and behavior.
3. Polymorphism

-Method overriding: Student and Admin provide their own implementations of displayDashboard() and getRole().
-Method overloading: Complaint contains overloaded updateStatus() methods, while ComplaintManager contains overloaded searchComplaint() methods.
4. Abstraction

User is an abstract class that defines common user behavior through abstract methods. The DataManager interface defines the contract for data operations, which is implemented by FileManager.
Additional Java Concepts

- Constructors and the super keyword.
- Static fields and methods for complaint ID counter management.
- Collections using ArrayList.
- Generics in file-management methods.
- Exception handling for file operations and application validation.
- Java Swing event handling and GUI components.
- File handling and object serialization.

Important Notes

- CampusFix is an academic project developed for learning and demonstration purposes.
- The application uses local file-based storage; it does not use a remote database or cloud service.
- Complaint images are copied into data/images/, and their file paths are stored with complaint records.
- The project folder structure should be preserved when running the application.
- Avoid committing generated runtime data or private user information to a public GitHub repository.
