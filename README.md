📘 Student Management System (Java Swing)

A desktop application built with Java and Swing that allows users to manage student information, subjects, and GPA calculations.
It supports adding, editing, deleting, filtering, and persisting student records using serialization and CSV import/export.

🚀 Features
🧑‍🎓 Student Management

Add, edit, and delete students

Supports multiple student types:

UndergraduateStudent

GraduatedStudent

Each student stores their major, year, and a list of subjects

📚 Subject Handling

Add subjects with:

Name

Credits

Grade (A–F)

GPA is calculated automatically based on subjects

💾 Data Persistence

Save/load student repository using binary serialization

Import/export using CSV files

🖥️ Graphical Interface (Swing)

Main UI with a table displaying all students

Dialogs for adding/editing student information

Icons for actions (add, edit, delete, save, open, import, export)

🧪 Unit Testing (JUnit)

Includes tests for:

GPA calculation

CSV import/export

Serialization

Repository functionality

📂 Project Structure
src/
 └─ sms/
     ├─ ui/               # Swing UI
     ├─ model/            # Person, Student, Subjects
     ├─ persistence/      # Serialization & CSV handling
     └─ repository/       # StudentRepository logic
test/
 └─ sms/
     ├─ CsvManagerTest.java
     ├─ GpaCalculationTest.java
     └─ PersistenceTest.java

🛠️ Technologies Used

Java 17+

Swing (UI)

Java Collections Framework

Serialization

JUnit 5

IntelliJ IDEA

▶️ How to Run

Clone the repository:

git clone https://github.com/hindmanssouri/Student-Management-System-App.git


Open the project in IntelliJ IDEA

Build the project

Run Main.java
