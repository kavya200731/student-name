
import java.sql.*;
import java.util.*;

public class StudentNameManagement {

    static final String URL =
        "jdbc:mysql://localhost:3306/student_db";
    static final String USER = "root";
    static final String PASSWORD = "MySQL@123";

    public static void main(String[] args) {

        LinkedHashSet<String> students = new LinkedHashSet<>();

        try {
            Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            // 1. Retrieve names from MySQL
            String sql = "SELECT student_name FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            // 2. Store names in LinkedHashSet
            while (rs.next()) {
                students.add(rs.getString("student_name"));
            }

            System.out.println("STUDENT NAME MANAGEMENT");
            System.out.println("------------------------");

            // 3, 4, 5. Display unique names in insertion order
            System.out.println("\nStudent Names:");
            for (String name : students) {
                System.out.println(name);
            }

            // 6. Search using contains()
            String searchName = "Kavya";

            if (students.contains(searchName)) {
                System.out.println("\n" + searchName + " found!");
            } else {
                System.out.println("\n" + searchName + " not found!");
            }

            // 7. Add a new student name
            String newName = "Rahul";

            if (students.add(newName)) {
                System.out.println("\n" + newName + " added!");
            } else {
                System.out.println("\nName already exists!");
            }

            // Insert new name into MySQL
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO students (student_name, department) VALUES (?, ?)"
            );

            ps.setString(1, newName);
            ps.setString(2, "CSE");
            ps.executeUpdate();

            // 8. Remove a student name
            String removeName = "Upesh";

            if (students.remove(removeName)) {
                System.out.println(removeName + " removed!");
            } else {
                System.out.println(removeName + " not found!");
            }

            // 9. Display unique count
            System.out.println("\nUpdated Student Names:");

            for (String name : students) {
                System.out.println(name);
            }

            System.out.println("\nTotal Unique Students: "
                    + students.size());

            rs.close();
            st.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
