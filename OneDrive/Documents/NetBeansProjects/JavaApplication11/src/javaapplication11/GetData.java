
package javaapplication11;
import java.sql.*;
public class GetData {
    public static void main(String[] args) {
        try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        String URL="jdbc:mysql://localhost/MySchool";
        String USER="root";
        String PASSWORD="";
        Connection con=DriverManager.getConnection(URL,USER,PASSWORD);
        PreparedStatement stmt=con.prepareStatement("select * from teacher where id=?");
        stmt.setInt(1, 300);
        ResultSet rs=stmt.executeQuery();
        while(rs.next()){
        int tId=rs.getInt("id");
        int tAge=rs.getInt("age");
        String tName=rs.getString("name");
        double tSalary=rs.getDouble("Salary");
            System.out.println(tId + " " + tAge + " " + tName + " " + tSalary);
        }
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
