package airlinereservationsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class BoardingPass extends JFrame implements ActionListener {

    JTextField tfpnr;
    JLabel tfname, tfnationality, labelfcode, labeldate, lblseat, lblstatus;
    JLabel lblFrom, lblTo, lblDepartureTime, lblArrivalTime, lblPrice;
    JButton fetchButton;

    public BoardingPass() {
        setTitle("BOARDING PASS");
        getContentPane().setBackground(new Color(245, 247, 250));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(980, 420);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel heading = new JLabel("AIR INDIA");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setForeground(new Color(18, 118, 189));
        heading.setBounds(30, 10, 300, 40);
        add(heading);

        JLabel subheading = new JLabel("BOARDING PASS");
        subheading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        subheading.setForeground(new Color(80, 80, 80));
        subheading.setBounds(30, 44, 300, 26);
        add(subheading);

        JLabel lblaadhar = new JLabel("PNR DETAILS");
        lblaadhar.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblaadhar.setBounds(30, 85, 120, 24);
        add(lblaadhar);

        tfpnr = new JTextField();
        tfpnr.setBounds(150, 85, 140, 26);
        tfpnr.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(tfpnr);

        fetchButton = new JButton("Fetch");
        fetchButton.setBackground(new Color(18, 118, 189));
        fetchButton.setForeground(Color.WHITE);
        fetchButton.setFocusPainted(false);
        fetchButton.setBounds(305, 85, 90, 26);
        fetchButton.addActionListener(this);
        add(fetchButton);

        // Left ticket panel
        JPanel ticket = new JPanel(null);
        ticket.setBackground(Color.WHITE);
        ticket.setBounds(30, 125, 620, 240);
        ticket.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        add(ticket);

        // Right stub panel — moved slightly upward
        JPanel stub = new JPanel(null);
        stub.setBackground(Color.WHITE);
        stub.setBounds(670, 115, 270, 248);
        stub.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        add(stub);

        // Blue band
        JPanel band = new JPanel(null);
        band.setBackground(new Color(18, 118, 189));
        band.setBounds(0, 0, 620, 60);
        ticket.add(band);

        JLabel bandTitle = new JLabel("BOARDING PASS");
        bandTitle.setForeground(Color.WHITE);
        bandTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        bandTitle.setBounds(16, 12, 300, 36);
        band.add(bandTitle);

        // Left ticket info — reduced label-value spacing
        JLabel l1 = new JLabel("PASSENGER");
        l1.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        l1.setForeground(new Color(90, 90, 90));
        l1.setBounds(16, 74, 160, 18);
        ticket.add(l1);

        tfname = new JLabel("—");
        tfname.setFont(new Font("Segoe UI", Font.BOLD, 15));
        tfname.setBounds(16, 88, 260, 20);
        ticket.add(tfname);

        JLabel l2 = new JLabel("NATIONALITY");
        l2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        l2.setForeground(new Color(90, 90, 90));
        l2.setBounds(300, 74, 160, 18);
        ticket.add(l2);

        tfnationality = new JLabel("—");
        tfnationality.setFont(new Font("Segoe UI", Font.BOLD, 15));
        tfnationality.setBounds(300, 88, 260, 20);
        ticket.add(tfnationality);

        JLabel l3 = new JLabel("FLIGHT");
        l3.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        l3.setForeground(new Color(90, 90, 90));
        l3.setBounds(16, 130, 100, 18);
        ticket.add(l3);

        labelfcode = new JLabel("—");
        labelfcode.setFont(new Font("Segoe UI", Font.BOLD, 15));
        labelfcode.setBounds(16, 144, 100, 20);
        ticket.add(labelfcode);

        JLabel l4 = new JLabel("DATE");
        l4.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        l4.setForeground(new Color(90, 90, 90));
        l4.setBounds(180, 130, 100, 18);
        ticket.add(l4);

        labeldate = new JLabel("—");
        labeldate.setFont(new Font("Segoe UI", Font.BOLD, 15));
        labeldate.setBounds(180, 144, 140, 20);
        ticket.add(labeldate);

        JLabel l5 = new JLabel("SEAT");
        l5.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        l5.setForeground(new Color(90, 90, 90));
        l5.setBounds(340, 130, 100, 18);
        ticket.add(l5);

        lblseat = new JLabel("—");
        lblseat.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblseat.setBounds(340, 144, 100, 20);
        ticket.add(lblseat);

        JLabel l6 = new JLabel("STATUS");
        l6.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        l6.setForeground(new Color(90, 90, 90));
        l6.setBounds(16, 190, 100, 18);
        ticket.add(l6);

        lblstatus = new JLabel("—");
        lblstatus.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblstatus.setBounds(16, 204, 200, 20);
        ticket.add(lblstatus);

        // Right stub band
        JPanel stubBand = new JPanel(null);
        stubBand.setBackground(new Color(18, 118, 189));
        stubBand.setBounds(0, 0, 270, 53);
        stub.add(stubBand);

        JLabel stubTitle = new JLabel("BOARDING PASS");
        stubTitle.setForeground(Color.WHITE);
        stubTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        stubTitle.setBounds(12, 14, 200, 24);
        stubBand.add(stubTitle);

        // Adjusted to avoid overlap and improve spacing
        JLabel s1 = new JLabel("FROM");
        s1.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        s1.setForeground(new Color(100, 100, 100));
        s1.setBounds(10, 60, 240, 14);
        stub.add(s1);

        lblFrom = new JLabel("—");
        lblFrom.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblFrom.setBounds(10, 74, 240, 18);
        stub.add(lblFrom);

        JLabel s2 = new JLabel("TO");
        s2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        s2.setForeground(new Color(100, 100, 100));
        s2.setBounds(10, 94, 240, 14);
        stub.add(s2);

        lblTo = new JLabel("—");
        lblTo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTo.setBounds(10, 108, 240, 18);
        stub.add(lblTo);

        JLabel s3 = new JLabel("DEPARTURE TIME");
        s3.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        s3.setForeground(new Color(100, 100, 100));
        s3.setBounds(10, 134, 240, 14);
        stub.add(s3);

        lblDepartureTime = new JLabel("—");
        lblDepartureTime.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblDepartureTime.setBounds(10, 148, 240, 18);
        stub.add(lblDepartureTime);

        JLabel s4 = new JLabel("ARRIVAL TIME");
        s4.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        s4.setForeground(new Color(100, 100, 100));
        s4.setBounds(10, 174, 240, 14);
        stub.add(s4);

        lblArrivalTime = new JLabel("—");
        lblArrivalTime.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblArrivalTime.setBounds(10, 188, 240, 18);
        stub.add(lblArrivalTime);

        JLabel s5 = new JLabel("PRICE");
        s5.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        s5.setForeground(new Color(100, 100, 100));
        s5.setBounds(10, 214, 240, 14);
        stub.add(s5);

        lblPrice = new JLabel("—");
        lblPrice.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblPrice.setBounds(10, 228, 240, 18);
        stub.add(lblPrice);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == fetchButton) {
            String pnr = tfpnr.getText();
            if (pnr == null || pnr.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "ENTER PNR FIRST.");
                return;
            }
            try {
                Conn conn = new Conn();
                String query = "select * from reservation where PNR = '" + pnr + "'";
                ResultSet rs = conn.s.executeQuery(query);

                if (rs.next()) {
                    tfname.setText(rs.getString("name"));
                    tfnationality.setText(rs.getString("nationality"));
                    labelfcode.setText(rs.getString("flightcode"));
                    labeldate.setText(rs.getString("ddate"));
                    lblseat.setText(rs.getString("seat_no"));
                    lblstatus.setText(rs.getString("status"));

                    String q2 = "select * from flight where F_CODE = '" + rs.getString("flightcode") + "'";
                    ResultSet rsf = conn.s.executeQuery(q2);
                    if (rsf.next()) {
                        lblFrom.setText(rsf.getString("source"));
                        lblTo.setText(rsf.getString("destination"));
                        lblDepartureTime.setText(rsf.getString("departure"));
                        lblArrivalTime.setText(rsf.getString("arrival"));
                        lblPrice.setText("₹" + rsf.getString("price"));
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "PLEASE ENTER CORRECT PNR");
                }
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "ERROR FETCHING DATA: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        new BoardingPass();
    }
}
