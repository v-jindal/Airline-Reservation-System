package airlinereservationsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.*;

public class Cancel extends JFrame implements ActionListener {

    JTextField tpnr;
    JLabel tfname, tcancel, tfcode, ldate;
    JButton bookflight, fetchButton, flight;
    JTextArea treason;
    JScrollPane reasonScroll;

    public Cancel() {
        getContentPane().setBackground(new Color(245, 247, 250));
        setLayout(null);

        Random random = new Random();

        JLabel heading = new JLabel("TICKET CANCELLATION", SwingConstants.CENTER);
        heading.setBounds(180, 20, 400, 35);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 32));
        heading.setForeground(Color.BLACK);
        add(heading);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinereservationsystem/icons/cancel.png"));
        Image i2 = i1.getImage().getScaledInstance(230, 230, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(520, 80, 260, 260); 
        add(image);

        JLabel lpnr = new JLabel("PNR NUMBER");
        lpnr.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lpnr.setBounds(60, 90, 150, 25);
        add(lpnr);

        tpnr = new JTextField();
        tpnr.setBounds(220, 90, 150, 28);
        add(tpnr);

        fetchButton = new JButton("SHOW DETAILS");
        fetchButton.setBackground(Color.lightGray);
        fetchButton.setForeground(Color.WHITE);
        fetchButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        fetchButton.setFocusPainted(false);
        fetchButton.setBounds(380, 90, 130, 30);
        fetchButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        fetchButton.addActionListener(this);
        add(fetchButton);

        JLabel lreason = new JLabel("REASON");
        lreason.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lreason.setBounds(60, 245, 150, 25);
        add(lreason);
        
        JLabel lname = new JLabel("NAME");
        lname.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lname.setBounds(60, 125, 150, 25);
        add(lname);

        tfname = new JLabel();
        tfname.setBounds(220, 125, 200, 25);
        add(tfname);

        JLabel lcancel = new JLabel("CANCELLATION NO");
        lcancel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lcancel.setBounds(60, 155, 150, 25);
        add(lcancel);

        tcancel = new JLabel("" + random.nextInt(1000000));
        tcancel.setBounds(220, 155, 200, 25);
        add(tcancel);

        JLabel lbladdress = new JLabel("FLIGHT CODE");
        lbladdress.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lbladdress.setBounds(60, 185, 150, 25);
        add(lbladdress);

        tfcode = new JLabel();
        tfcode.setBounds(220, 185, 200, 25);
        add(tfcode);

        JLabel lblgender = new JLabel("DATE");
        lblgender.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblgender.setBounds(60, 215, 150, 25);
        add(lblgender);

        ldate = new JLabel();
        ldate.setBounds(220, 215, 150, 25);
        add(ldate);

        lreason = new JLabel("REASON");
        lreason.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lreason.setBounds(60, 245, 150, 25);
        add(lreason);

        treason = new JTextArea();
        treason.setLineWrap(true);
        treason.setWrapStyleWord(true);
        treason.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        reasonScroll = new JScrollPane(treason);
        reasonScroll.setBounds(220, 245, 300, 60);
        add(reasonScroll);

        flight = new JButton("CANCEL");
        flight.setBackground(new Color(220, 53, 69)); 
        flight.setForeground(Color.WHITE);
        flight.setFont(new Font("Segoe UI", Font.BOLD, 17));
        flight.setBorderPainted(false);
        flight.setFocusPainted(false);
        flight.setBounds(220, 320, 150, 35);
        flight.setCursor(new Cursor(Cursor.HAND_CURSOR));
        flight.addActionListener(this);
        add(flight);

        setSize(800, 520);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == fetchButton) {
            String pnr = tpnr.getText();

            try {
                Conn conn = new Conn();

                String query = "Select * from reservation where PNR = '" + pnr + "'";

                ResultSet rs = conn.s.executeQuery(query);

                if (rs.next()) {
                    tfname.setText(rs.getString("name"));
                    tfcode.setText(rs.getString("flightcode"));
                    ldate.setText(rs.getString("ddate"));
                } else {
                    JOptionPane.showMessageDialog(null, "PLEASE ENTER CORRECT PNR");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == flight) {
            String name = tfname.getText();
            String pnr = tpnr.getText();
            String cancelno = tcancel.getText();
            String fcode = tfcode.getText();
            String date = ldate.getText();
            String reason = treason.getText();

            if (reason != null) reason = reason.replace("'", "''");
            if (name != null) name = name.replace("'", "''");
            if (fcode != null) fcode = fcode.replace("'", "''");
            if (pnr == null || pnr.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "PLEASE ENTER AND FETCH DETAILS FIRST.");
                return;
            }

            try {
                Conn conn = new Conn();
                String query = "INSERT INTO cancel (pnr, name, cancelno, fcode, ddate, reason) VALUES ('" + pnr + "', '" + name + "', '" + cancelno + "', '" + fcode + "', '" + date + "', '" + reason + "')";
                conn.s.executeUpdate(query);
                conn.s.executeUpdate("Delete from reservation where PNR = '" + pnr + "'");

                JOptionPane.showMessageDialog(null, "TICKET CANCELLED");
                setVisible(false);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new Cancel();
    }
}
