package airlinereservationsystem;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class FlightInfo extends JFrame{
    
    public FlightInfo(){
        getContentPane().setBackground(new Color(245, 247, 250));
        setLayout(new BorderLayout(12, 12));
        setTitle("FLIGHT INFORMATION");
        
        JTable table = new JTable();
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(25);
        table.setGridColor(new Color(230, 230, 230));
        table.setSelectionBackground(new Color(70, 130, 180));
        table.setSelectionForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Segoe UI Semibold", Font.PLAIN, 13));
        table.getTableHeader().setBackground(new Color(60, 63, 65)); // dark gray
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setOpaque(true);
        
        try{
           Conn conn=new Conn();
           ResultSet rs=conn.s.executeQuery("Select * from flight");
           table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception ex){
            ex.printStackTrace();
        }
        
        JScrollPane jsp=new JScrollPane(table);
        jsp.setBounds(0,0,800,500);
        add(jsp);
        
        setSize(800,500);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    public static void main(String[] args){
       new FlightInfo(); 
    }
}
