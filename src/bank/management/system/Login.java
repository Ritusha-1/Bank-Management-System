package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import java.util.*;

public class Login extends JFrame implements ActionListener{

    JButton login,signup;
    JTextField accField;
    JPasswordField pinField;
    JLabel text,accno,pin;

    Login(){
        setTitle("Automated Teller Machine");
        setLayout(null);
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/bankimg.jpeg"));
        Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(10,10,90,90);
        add(image);

        text=new JLabel("WELCOME");
        text.setFont(new Font("Baskerville Old Face",Font.BOLD,18));
        text.setBounds(350,30,100,40);
        add(text);

        accno=new JLabel("Account Number:");
        accno.setFont(new Font("Times New Roman",Font.BOLD,18));
        accno.setBounds(10,40,150,150);
        add(accno);
       
        pin=new JLabel("Pin Number:");
        pin.setFont(new Font("Times New Roman",Font.BOLD,18));
        pin.setBounds(10,40,200,190);
        add(pin);
        
        accField=new JTextField();
        accField.setBounds(160,105,360,20);
        add(accField);

        pinField=new JPasswordField();
        pinField.setBounds(160,125,360,20);
        add(pinField);

        login=new JButton("Log in");
        login.setBounds(280,150,100,20);
        login.setBackground(Color.GRAY);
        login.setForeground(Color.BLACK);
        login.addActionListener(this);
        add(login);

       
        signup=new JButton("Sign up");
        signup.setBounds(880,10,90,20);
        signup.setBackground(Color.GRAY);
        signup.setForeground(Color.BLACK);
        signup.addActionListener(this);
        add(signup);


        setSize(1000,500);
        setVisible(true);
        setLocation(200,200);
        
    }

    public void actionPerformed(ActionEvent ae){

        try {
            if(ae.getSource()==login){
                Connect c=new Connect();
                String accnumber=accField.getText();
                String pinnumber=pinField.getText();
                String query="select * from login where accno= '"+accnumber+"' and pin= '"+pinnumber+"'";


            ResultSet res = c.s.executeQuery(query);
            if(res.next()){
                setVisible(false);
                new Transaction(pinnumber).setVisible(true);
            }
            else{
                JOptionPane.showMessageDialog(null,"Incorrect Account Number or Pin");
            }
        }
        else if(ae.getSource()==signup){
            setVisible(false);
            new FirstSignup().setVisible(true);
            
        }
    }
        catch (Exception e) {
            System.out.println(e);
        }


    }
    public static void main(String[] args) {
        new Login().setVisible(true);
        
    }
    
}
