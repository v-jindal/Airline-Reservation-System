package airlinereservationsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener{
    JButton submit,reset,close;
    JTextField user;
    JPasswordField pass;
    public Login(){
        getContentPane().setBackground(Color.LIGHT_GRAY);
        setLayout(null);
        
        JLabel username=new JLabel("USERNAME");
        username.setBounds(20, 20, 100, 20);
        add(username);
        
        JLabel password=new JLabel("PASSWORD");
        password.setBounds(20, 60, 100, 20);
        add(password);
        
        user=new JTextField();
        user.setBounds(130, 20, 200, 20);
        add(user);
        
        pass=new JPasswordField();
        pass.setBounds(130, 60, 200, 20);
        add(pass);
        
        reset=new JButton("RESET");
        reset.setBounds(40, 120, 120, 20);
        reset.addActionListener(this);
        add(reset);
        
        submit=new JButton("SUBMIT");
        submit.setBounds(190, 120, 120, 20);
        submit.addActionListener(this);
        add(submit);
        
        close=new JButton("CLOSE");
        close.setBounds(120, 160, 120, 20);
        close.addActionListener(this);
        add(close);
        
        setSize(400,250);
        setLocation(600,250);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==submit){
            String uname=user.getText();
            String p=new String(pass.getPassword());
            try{
                Conn c=new Conn();
                String query="select *from login where username= '"+ uname +"' and password= '"+ p +"'";
                ResultSet rs= c.s.executeQuery(query);
                if(rs.next()){
                   new Home();
                   setVisible(false);
                }else{
                    JOptionPane.showMessageDialog(null, "INVALID USERNAME OR PASSWORD");
                    setVisible(false);
                }
            }catch(Exception ex){
                ex.printStackTrace();
            }
        }
        else if(e.getSource()==close){
            setVisible(false);
        }
        else if(e.getSource()==reset){
            user.setText("");
            pass.setText("");
        }
    }
    public static void main(String[] args){
       new Login();
    } 
}