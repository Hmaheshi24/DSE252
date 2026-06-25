
package javaapplication11;
import java.sql.*;
public class DBConnectivity {
    public static void main(String[] args) {
        
        try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        String URL="jdbc:mysql://localhost/MySchool";
        String USER="root";
        String PASSWORD="";
        Connection con=DriverManager.getConnection(URL,USER,PASSWORD);
        PreparedStatement stmt=con.prepareStatement("insert into teacher(id,name,age,salary)values(?,?,?,?)");
        stmt.setInt(1, 300);
        stmt.setString(2, "Nadee Bandara");
        stmt.setInt(3, 26);
        stmt.setDouble(4, 96000.00);
        stmt.executeUpdate();
        }
        catch(Exception e){
            System.out.println();}
    }
}
