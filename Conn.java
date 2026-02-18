package airlinereservationsystem;
import java.sql.*;
public class Conn {
    Connection c;
    Statement s;
    public Conn(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            c= DriverManager.getConnection("jdbc:mysql://localhost:3306/AirlineReservationSystem","root","Vanshu@83989");
            s=c.createStatement();
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}