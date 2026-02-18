package airlinereservationsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.*;

public class BookFlight extends JFrame implements ActionListener {

    JTextField tfaadhar, tfseatno;
    JLabel tfname, tfnationality, tfaddress, labelgender, labelfname, labelfcode;
    JButton bookflight, fetchButton, flight;
    Choice source, destination, statusChoice;
    JDateChooser dcdate;

    public BookFlight() {
        getContentPane().setBackground(new Color(245, 247, 250));
        setLayout(null);

        JLabel heading = new JLabel("BOOK FLIGHT", SwingConstants.CENTER);
        heading.setBounds(0, 20, 1100, 35);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 34));
        heading.setForeground(Color.BLACK);
        add(heading);

        JLabel lblaadhar = new JLabel("AADHAR");
        lblaadhar.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblaadhar.setBounds(60, 90, 150, 25);
        add(lblaadhar);

        tfaadhar = new JTextField();
        tfaadhar.setBounds(220, 90, 150, 28);
        add(tfaadhar);

        fetchButton = new JButton("FETCH USER");
        fetchButton.setBackground(Color.lightGray);
        fetchButton.setForeground(Color.WHITE);
        fetchButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        fetchButton.setFocusPainted(false);
        fetchButton.setBounds(380, 90, 130, 30);
        fetchButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        fetchButton.addActionListener(this);
        add(fetchButton);

        JLabel lblname = new JLabel("NAME");
        lblname.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblname.setBounds(60, 125, 150, 25);
        add(lblname);

        tfname = new JLabel();
        tfname.setBounds(220, 125, 200, 25);
        add(tfname);

        JLabel lblnationality = new JLabel("NATIONALITY");
        lblnationality.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblnationality.setBounds(60, 155, 150, 25);
        add(lblnationality);

        tfnationality = new JLabel();
        tfnationality.setBounds(220, 155, 200, 25);
        add(tfnationality);

        JLabel lbladdress = new JLabel("ADDRESS");
        lbladdress.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lbladdress.setBounds(60, 185, 150, 25);
        add(lbladdress);

        tfaddress = new JLabel();
        tfaddress.setBounds(220, 185, 200, 25);
        add(tfaddress);

        JLabel lblgender = new JLabel("GENDER");
        lblgender.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblgender.setBounds(60, 215, 150, 25);
        add(lblgender);

        labelgender = new JLabel();
        labelgender.setBounds(220, 215, 150, 25);
        add(labelgender);

        JLabel lblsource = new JLabel("SOURCE");
        lblsource.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblsource.setBounds(60, 245, 150, 25);
        add(lblsource);

        source = new Choice();
        source.setBounds(220, 245, 150, 25);
        add(source);

        JLabel lbldest = new JLabel("DESTINATION");
        lbldest.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lbldest.setBounds(60, 275, 150, 25);
        add(lbldest);

        destination = new Choice();
        destination.setBounds(220, 275, 150, 25);
        add(destination);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from flight");
            while (rs.next()) {
                source.add(rs.getString("source"));
                destination.add(rs.getString("destination"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        flight = new JButton("FETCH FLIGHTS");
        flight.setBackground(Color.lightGray);
        flight.setForeground(Color.WHITE);
        flight.setFont(new Font("Segoe UI", Font.BOLD, 13));
        flight.setFocusPainted(false);
        flight.setBounds(380, 275, 130, 30);
        flight.setCursor(new Cursor(Cursor.HAND_CURSOR));
        flight.addActionListener(this);
        add(flight);

        JLabel lblfname = new JLabel("FLIGHT NAME");
        lblfname.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblfname.setBounds(60, 305, 150, 25);
        add(lblfname);

        labelfname = new JLabel();
        labelfname.setBounds(220, 305, 150, 25);
        add(labelfname);

        JLabel lblfcode = new JLabel("FLIGHT CODE");
        lblfcode.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblfcode.setBounds(60, 335, 150, 25);
        add(lblfcode);

        labelfcode = new JLabel();
        labelfcode.setBounds(220, 335, 150, 25);
        add(labelfcode);

        JLabel lbldate = new JLabel("DATE OF TRAVEL");
        lbldate.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lbldate.setBounds(60, 365, 150, 25);
        add(lbldate);

        dcdate = new JDateChooser();
        dcdate.setBounds(220, 365, 150, 25);
        add(dcdate);

        JLabel lblseat = new JLabel("SEAT NO");
        lblseat.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblseat.setBounds(60, 395, 150, 25);
        add(lblseat);

        tfseatno = new JTextField();
        tfseatno.setBounds(220, 395, 150, 25);
        add(tfseatno);

        JLabel lblstatus = new JLabel("STATUS");
        lblstatus.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblstatus.setBounds(60, 425, 150, 25);
        add(lblstatus);

        statusChoice = new Choice();
        statusChoice.add("CONFIRMED");
        statusChoice.add("PENDING");
        statusChoice.add("CANCELLED");
        statusChoice.setBounds(220, 425, 150, 25);
        add(statusChoice);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinereservationsystem/icons/details.png"));
        Image i2 = i1.getImage().getScaledInstance(420, 320, Image.SCALE_SMOOTH);
        JLabel lblimage = new JLabel(new ImageIcon(i2));
        lblimage.setBounds(550, 120, 450, 320);
        add(lblimage);

        bookflight = new JButton("BOOK FLIGHT");
        bookflight.setBackground(Color.lightGray);
        bookflight.setForeground(Color.WHITE);
        bookflight.setFont(new Font("Segoe UI", Font.BOLD, 14));
        bookflight.setFocusPainted(false);
        bookflight.setBounds(220, 470, 150, 32);
        bookflight.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bookflight.addActionListener(this);
        add(bookflight);

        setSize(1100, 650);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        try {
            if (ae.getSource() == fetchButton) {
                Conn conn = new Conn();
                ResultSet rs = conn.s.executeQuery("select * from passenger where aadhar = '" + tfaadhar.getText() + "'");
                if (rs.next()) {
                    tfname.setText(rs.getString("name"));
                    tfnationality.setText(rs.getString("nationality"));
                    tfaddress.setText(rs.getString("address"));
                    labelgender.setText(rs.getString("gender"));
                } else {
                    JOptionPane.showMessageDialog(null, "PLEASE ENTER CORRECT AADHAR");
                }
            } else if (ae.getSource() == flight) {
                Conn conn = new Conn();
                ResultSet rs = conn.s.executeQuery("select * from flight where source = '" + source.getSelectedItem() + "' and destination = '" + destination.getSelectedItem() + "'");
                if (rs.next()) {
                    labelfname.setText(rs.getString("f_name"));
                    labelfcode.setText(rs.getString("f_code"));
                } else {
                    JOptionPane.showMessageDialog(null, "NO FLIGHTS FOUND");
                }
            } else {
                Conn conn = new Conn();
                Random random = new Random();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                String ddate = sdf.format(dcdate.getDate()); 

                String query = "INSERT INTO reservation VALUES('PNR" + random.nextInt(1000000) +
                "', 'TICK" + random.nextInt(10000) + "', '" + tfaadhar.getText() + "', '" + tfname.getText() + "', '" +
                tfnationality.getText() + "', '" + labelfname.getText() + "', '" + labelfcode.getText() + "', '" +
                source.getSelectedItem() + "', '" + destination.getSelectedItem() + "', '" +
                ddate + "', '" + tfseatno.getText() + "', '" + statusChoice.getSelectedItem() + "')";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "TICKET BOOKED SUCCESSFULLY");
                setVisible(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new BookFlight();
    }
}
