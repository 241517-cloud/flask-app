// StudentManager.java - Student Management System (Java)
import java.util.*;
import java.sql.*;
import java.io.*;

public class StudentManager {

    // Bad practice: hardcoded credentials (security issue)
    private static final String DB_URL = "jdbc:mysql://localhost/school";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "password123";
    private static final String SECRET = "mysecrettoken123";

    // Bad practice: public mutable fields
    public ArrayList<String> studentNames = new ArrayList<>();
    public int totalStudents = 0;

    // Bad practice: no input validation, SQL Injection vulnerability
    public void getStudentByName(String name) {
        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            // SQL Injection vulnerability!
            String query = "SELECT * FROM students WHERE name = '" + name + "'";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                System.out.println(rs.getString("name"));
            }
        } catch (Exception e) {
            // Bad: swallowing exception
            e.printStackTrace();
        }
    }

    // Bad practice: returning null
    public String findStudent(String id) {
        for (String name : studentNames) {
            if (name.equals(id)) {
                return name;
            }
        }
        return null;  // should throw exception or use Optional
    }

    // Bad practice: unnecessary object creation in loop
    public void printAllStudents() {
        for (int i = 0; i < studentNames.size(); i++) {
            String output = new String("Student: " + studentNames.get(i));
            System.out.println(output);
        }
    }

    // Bad practice: catching generic Exception
    public void loadFromFile(String filename) {
        try {
            FileReader fr = new FileReader(filename);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while ((line = br.readLine()) != null) {
                studentNames.add(line);
            }
            // Bad: not closing resources (use try-with-resources)
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // Bad practice: very long method, doing too many things
    public void processAllStudents() {
        System.out.println("Processing students...");
        totalStudents = studentNames.size();
        System.out.println("Total: " + totalStudents);
        for (String student : studentNames) {
            System.out.println("Processing: " + student);
            String upper = student.toUpperCase();
            String lower = student.toLowerCase();
            int length = student.length();
            System.out.println("Upper: " + upper);
            System.out.println("Lower: " + lower);
            System.out.println("Length: " + length);
        }
        System.out.println("Done!");
    }

    // Bad practice: using == to compare strings
    public boolean checkName(String name) {
        String stored = "admin";
        if (name == stored) {      // should use .equals()
            return true;
        }
        return false;
    }

    // Bad: empty catch block
    public void riskyOperation() {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            // swallowed silently
        }
    }

    public static void main(String[] args) {
        StudentManager sm = new StudentManager();
        sm.studentNames.add("Alice");
        sm.studentNames.add("Bob");
        sm.studentNames.add("Charlie");
        sm.processAllStudents();
        System.out.println(sm.checkName("admin"));
        // Bad: directly passing user input to SQL
        sm.getStudentByName("Alice' OR '1'='1");
    }
}
