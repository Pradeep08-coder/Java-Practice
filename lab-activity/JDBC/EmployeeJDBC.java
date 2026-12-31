import java.sql.*;
public class EmployeeJDBC {
    static final String URL="jdbc:mysql://localhost:3306/employee_db",USER="YOUR_USERNAME",PASSWORD="YOUR_PASSWORD";
    public static void main(String[]a) {
        try(Connection c=DriverManager.getConnection(URL,USER,PASSWORD)) {
            try(PreparedStatement p=c.prepareStatement("INSERT INTO employee VALUES(?,?,?,?,?)")) {
                p.setInt(1,1);
                p.setString(2,"Asha");
                p.setString(3,"Developer");
                p.setDouble(4,35000);
                p.setString(5,"IT");
                p.executeUpdate();
            }
            list(c);
            try(PreparedStatement p=c.prepareStatement("UPDATE employee SET salary=? WHERE emp_id=?")) {
                p.setDouble(1,40000);
                p.setInt(2,1);
                p.executeUpdate();
            }
            try(PreparedStatement p=c.prepareStatement("DELETE FROM employee WHERE emp_id=?")) {
                p.setInt(1,999);
                p.executeUpdate();
            }
        }
        catch(SQLException e) {
            System.err.println(e.getMessage());
        }
    }
    static void list(Connection c)throws SQLException {
        try(Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM employee")) {
            while(r.next())System.out.println(r.getInt(1)+" "+r.getString(2)+" "+r.getString(3)+" "+r.getDouble(4)+" "+r.getString(5));
        }
    }
}
