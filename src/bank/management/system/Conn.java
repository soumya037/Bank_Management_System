package bank.management.system;
import java.sql.*;

public class Conn {
    Connection c;
    Statement s;

    public Conn() {
        try {
            // Load the JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to MySQL database (edit username & password)
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankmanagementsystem", "root", "Soumya@2006.12");

            // Create statement
            s = c.createStatement();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
