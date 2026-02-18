package airlinereservationsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class JourneyDetails extends JFrame implements ActionListener{
    JTable table;
    JTextField pnr;
    JButton show;

    public JourneyDetails(){
        getContentPane().setBackground(new Color(245, 247, 250));
        setLayout(null); // simple absolute layout to avoid major refactor
        setTitle("FLIGHT INFORMATION");

        JLabel heading = new JLabel("FLIGHT INFORMATION");
        heading.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 20));
        heading.setForeground(new Color(35, 47, 62));
        heading.setBounds(20, 10, 300, 30);
        add(heading);

        JLabel lpnr=new JLabel("PNR DETAILS");
        lpnr.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lpnr.setBounds(20, 55, 100, 25);
        add(lpnr);

        pnr=new JTextField();
        pnr.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        pnr.setBounds(130, 55, 180, 28);
        add(pnr);

        show=new JButton("SHOW DETAILS");
        show.setBackground(new Color(224, 240, 255)); 
        show.setForeground(Color.BLACK);
        show.setFocusPainted(false);
        show.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        show.setBounds(330, 55, 140, 28);
        show.addActionListener(this);
        add(show);

        table = new JTable();
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(26);
        table.setGridColor(new Color(230,230,230));
        table.setSelectionBackground(new Color(17,82,147));
        table.setSelectionForeground(Color.WHITE);

        table.getTableHeader().setFont(new Font("Segoe UI Semibold", Font.PLAIN, 13));
        table.getTableHeader().setPreferredSize(new Dimension(100, 28));
        table.getTableHeader().setBackground(new Color(60, 63, 65));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setOpaque(true);

        JScrollPane jsp=new JScrollPane(table);
        jsp.setBounds(20, 120, 980, 360);
        add(jsp);

        setSize(1040, 560);
        setLocationRelativeTo(null);
        setResizable(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        try{
           Conn conn=new Conn();
           String inputPNR = pnr.getText().trim();

           if(inputPNR.length() == 0){
               JOptionPane.showMessageDialog(this, "Please enter a PNR.", "Input required", JOptionPane.WARNING_MESSAGE);
               return;
           }

           ResultSet rs = conn.s.executeQuery("Select * from reservation where PNR = '"+inputPNR+"'");

           if(rs == null || !rs.isBeforeFirst()){
               table.setModel(new javax.swing.table.DefaultTableModel());
               JOptionPane.showMessageDialog(this, "INVALID PNR ENTERED", "No results", JOptionPane.ERROR_MESSAGE);
               return;
           }

           table.setModel(net.proteanit.sql.DbUtils.resultSetToTableModel(rs));

        }catch(Exception ex){
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "An error occurred while fetching details.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args){
       new JourneyDetails(); 
    }
}