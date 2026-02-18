package airlinereservationsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddCustomer extends JFrame implements ActionListener{
    
    JTextField tname,tphone,taadhar,tnationality,taddress;
    JRadioButton rmale,rfemale;
    
    public AddCustomer(){
        getContentPane().setBackground(new Color(245, 247, 250));
        setLayout(null);
        
        JLabel heading = new JLabel("ADD CUSTOMER DETAILS", SwingConstants.CENTER);
        heading.setBounds(220, 10, 420, 40);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 26));
        heading.setForeground(new Color(22, 50, 92));
        add(heading);
        
        JLabel lname = new JLabel("NAME");
        lname.setBounds(60, 80, 140, 24);
        lname.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lname.setForeground(new Color(80, 80, 80));
        add(lname);
        
        tname = new JTextField();
        tname.setBounds(220, 80, 150, 28);
        tname.setFont(new Font("Tahoma", Font.PLAIN, 14));
        add(tname);
        
        JLabel lnationality = new JLabel("NATIONALITY");
        lnationality.setBounds(60, 130, 140, 24);
        lnationality.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lnationality.setForeground(new Color(80, 80, 80));
        add(lnationality);

        tnationality = new JTextField();
        tnationality.setBounds(220, 130, 150, 28);
        tnationality.setFont(new Font("Tahoma", Font.PLAIN, 14));
        add(tnationality);
        
        
        JLabel lphone = new JLabel("PHONE NO");
        lphone.setBounds(60, 180, 140, 24);
        lphone.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lphone.setForeground(new Color(80, 80, 80));
        add(lphone);

        tphone = new JTextField();
        tphone.setBounds(220, 180, 150, 28);
        tphone.setFont(new Font("Tahoma", Font.PLAIN, 14));
        add(tphone);
        
        JLabel laddress = new JLabel("ADDRESS");
        laddress.setBounds(60, 230, 140, 24);
        laddress.setFont(new Font("Tahoma", Font.PLAIN, 15));
        laddress.setForeground(new Color(80, 80, 80));
        add(laddress);

        taddress = new JTextField();
        taddress.setBounds(220, 230, 150, 28);
        taddress.setFont(new Font("Tahoma", Font.PLAIN, 14));
        add(taddress);
        
        JLabel laadhar = new JLabel("AADHAR NUMBER");
        laadhar.setBounds(60, 280, 140, 24);
        laadhar.setFont(new Font("Tahoma", Font.PLAIN, 15));
        laadhar.setForeground(new Color(80, 80, 80));
        add(laadhar);

        taadhar = new JTextField();
        taadhar.setBounds(220, 280, 150, 28);
        taadhar.setFont(new Font("Tahoma", Font.PLAIN, 14));
        add(taadhar);
        
        JLabel lgender = new JLabel("GENDER");
        lgender.setBounds(60, 330, 140, 24);
        lgender.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lgender.setForeground(new Color(80, 80, 80));
        add(lgender);

        ButtonGroup gendergroup = new ButtonGroup();

        rmale = new JRadioButton("MALE");
        rmale.setBounds(220, 330, 90, 24);
        rmale.setBackground(new Color(245, 247, 250));
        rmale.setFont(new Font("Tahoma", Font.PLAIN, 13));
        add(rmale);

        rfemale = new JRadioButton("FEMALE");
        rfemale.setBounds(320, 330, 80, 24);
        rfemale.setBackground(new Color(245, 247, 250));
        rfemale.setFont(new Font("Tahoma", Font.PLAIN, 13));
        add(rfemale);

        gendergroup.add(rmale);
        gendergroup.add(rfemale);
        
        JPanel card = new JPanel();
        card.setBounds(40, 65, 370, 310);
        card.setBackground(Color.WHITE);
        card.setOpaque(true);
        add(card);
        
        JButton save = new JButton("SAVE");
        save.setBounds(220, 390, 150, 36);
        save.setFocusPainted(false);
        save.setFont(new Font("Segoe UI", Font.BOLD, 15));
        save.setBackground(new Color(22, 50, 92)); // deep blue (matches heading)
        save.setForeground(Color.WHITE);
        save.addActionListener(this);
        add(save);
        
        ImageIcon image = new ImageIcon(ClassLoader.getSystemResource("airlinereservationsystem/icons/emp.png"));
        JLabel limage=new JLabel(image);
        limage.setBounds(500, 90, 260, 320);
        add(limage);
          
        setSize(825, 500);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent e){
        String name=tname.getText();
        String nationality=tnationality.getText();
        String phone=tphone.getText();
        String address=taddress.getText();
        String aadhar=taadhar.getText();
        String gender=null;
        if(rmale.isSelected()){
            gender="Male";
        }else{
            gender="Female";
        }
        
        try{
            Conn conn=new Conn();
            String query="INSERT INTO passenger (name, nationality, phone, address, aadhar, gender) VALUES ('"+name+"','"+nationality+"','"+phone+"','"+address+"','"+aadhar+"','"+gender+"')";
            conn.s.executeUpdate(query);
            JOptionPane.showMessageDialog(null, "CUSTOMER DETAILS ADDED SUCCESSFULLY");
            setVisible(false);
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
            
    public static void main(String[] args){
        new AddCustomer();
    }
}
