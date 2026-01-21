package miniproject;
import java.sql.*;

public class StudentDAO {

    public void insertStudent(String name, int marks) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO student(name, marks) VALUES (?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, name);
        ps.setInt(2, marks);
        ps.executeUpdate();
        con.close();
        System.out.println("Student added successfully");
    }

    public void viewStudents() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM student");

        System.out.println("ID  NAME   MARKS");
        while (rs.next()) {
            System.out.println(
                    rs.getInt("id") + "   " +
                    rs.getString("name") + "   " +
                    rs.getInt("marks")
            );
        }
        con.close();
    }

    public void updateMarks(int id, int marks) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "UPDATE student SET marks=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, marks);
        ps.setInt(2, id);
        ps.executeUpdate();
        con.close();
        System.out.println("Marks updated");
    }

    public void deleteStudent(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "DELETE FROM student WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
        System.out.println("Student deleted");
    }
}
