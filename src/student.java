import java.sql.*;
public class student {
    public static void main(String[] args) throws SQLException {
        //1.import the package
        //2.load and register the drive
        // class.forName("com.mysql.ci.jdbc.driver");
        String url = "jdbc:mysql://localhost:3306/student` ";
        String user_name = "root";
        String password = "nivashharshni@311405";
        Connection con = DriverManager.getConnection(url, user_name, password);
        System.out.println("MYSQL is connected sucesfully");
    }
}