CAMPUSFIX - University Complaint & Maintenance Management System
================================================================

NETBEANS MEIN KHOLNE KA TAREEQA
1. ZIP ko extract karein (folder ka naam CampusFix rahega).
2. NetBeans: File > Open Project > CampusFix folder select karein > Open Project.
3. Project par right-click > Run  (ya F6).
   Agar NetBeans "Resolve Problems" poochay to dobara Run karein; wo build files khud bana leta hai.
   JDK 8 ya us se naya koi bhi JDK chalega.

LOGIN DETAILS
Admin   : username = admin     password = admin123
Student : Login screen par "Student Registration" se naya account banayein.

FEATURES
- Student: registration, login, dashboard stats, complaint submit (image attach), My Complaints,
           pending complaint cancel, profile
- Admin  : dashboard + priority overview, saari complaints, search + filters (status/category/priority),
           status update + remarks, complaint details (image ke saath), student records
- Naye features: complaint Timeline, student Rating/Feedback, Overdue alert (admin login par pop-up),
           Forgot Password (username + email se), Reports screen (bar charts) + Export Report (data/reports/*.txt)
- Data   : Object Serialization - data/users.dat aur data/complaints.dat (restart ke baad bhi save rehta hai)
           Images: data/images folder mein copy hoti hain.
- Theme: Emerald Black (dark) - saare colors gui/Theme.java mein hain
- Passwords SHA-256 hash ho kar save hote hain.

PROJECT STRUCTURE
src/campusfix/model    : User (abstract), Student, Admin, Complaint
src/campusfix/manager  : DataManager (interface), FileManager, UserManager, ComplaintManager,
                         DashboardManager, AppContext
src/campusfix/gui      : LoginFrame, RegisterFrame, StudentDashboard, AdminDashboard,
                         ComplaintDetailsDialog, Theme
src/campusfix/main     : Main

OOP CONCEPTS KAHAN HAIN
- Abstraction     : User abstract class (displayDashboard(), getRole())
- Inheritance     : Student, Admin extends User
- Polymorphism    : overriding -> displayDashboard(); overloading -> ComplaintManager.searchComplaint(id) / (id, status)
- Encapsulation   : private fields, Complaint.status sirf updateStatus() se badalta hai
- Interface       : DataManager, implemented by FileManager
- Static          : Complaint.counter (unique ID: CF-1001...)
- Constructors    : User/Student/Admin/Complaint (super(...) call)
- ArrayList/Generics, Exception handling, File handling + Serialization, Packages, Swing GUI

NETBEANS KE BAGHAIR CHALANA
Windows: run.bat    Linux/Mac: ./run.sh
