import java.sql.*;
import java.util.*;

class Student {
    int rollNo;
    String name;
    int marks;

    public Student(int rollNo, String name, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return rollNo + " | " + name + " | " + marks;
    }
}

public class StudentManagementSystem {
    static final String URL = "jdbc:mysql://localhost:3306/student_db";
    static final String USER = "root";      // your MySQL username
    static final String PASSWORD = "root";  // your MySQL password

    static Connection conn;

    public static void main(String[] args) {
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n===== Student Management System =====");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Search Student by Roll No");
                System.out.println("4. Sort Students by Marks");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1: addStudent(sc); break;
                    case 2: viewStudents(); break;
                    case 3: searchStudent(sc); break;
                    case 4: sortStudents(); break;
                    case 5: 
                        conn.close();
                        System.out.println("Goodbye!");
                        return;
                    default: System.out.println("Invalid choice!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Add Student
    static void addStudent(Scanner sc) throws SQLException {
        System.out.print("Enter Roll No: ");
        int rollNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        String sql = "INSERT INTO students VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, rollNo);
        ps.setString(2, name);
        ps.setInt(3, marks);
        ps.executeUpdate();

        System.out.println("✅ Student added successfully!");
    }

    // View Students
    static void viewStudents() throws SQLException {
        String sql = "SELECT * FROM students";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        System.out.println("RollNo | Name | Marks");
        while (rs.next()) {
            System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getInt(3));
        }
    }

    // Search Student (DSA → Linear Search)
    static void searchStudent(Scanner sc) throws SQLException {
        System.out.print("Enter Roll No to Search: ");
        int rollNo = sc.nextInt();

        String sql = "SELECT * FROM students WHERE roll_no = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, rollNo);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Found: " + rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getInt(3));
        } else {
            System.out.println("❌ Student not found!");
        }
    }

    // Sort Students by Marks (DSA → Sorting)
    static void sortStudents() throws SQLException {
        String sql = "SELECT * FROM students";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        List<Student> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new Student(rs.getInt(1), rs.getString(2), rs.getInt(3)));
        }

        // Sort using Comparator
        list.sort((a, b) -> a.marks - b.marks);

        System.out.println("Students sorted by Marks:");
        for (Student s : list) {
            System.out.println(s);
        }
    }
}
