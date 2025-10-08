package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.sql.*;
import javax.swing.*;

public class Withdraw extends JFrame implements ActionListener{
     JTextField amount;
     JButton withdraw,cancel;
     String pin;
     JLabel text;

    Withdraw(String pin){
        this.pin=pin;
        setTitle("Deposit");
        setLayout(null);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(500,500,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,500,500);
        add(image);

        text=new JLabel("Enter amount");
        text.setFont(new Font("Calibri",Font.BOLD,15));
        text.setBounds(160,150,150,40);
        text.setForeground(Color.BLACK);
        image.add(text);

        amount=new JTextField();
        amount.setFont(new Font("Calibri",Font.BOLD,15));
        amount.setBounds(130,200,150,20);
        image.add(amount);

        withdraw=new JButton("Withdraw");
        withdraw.setFont(new Font("Calibri",Font.BOLD,10));
        withdraw.setBounds(130,245,75,20);
        withdraw.setForeground(Color.BLACK);
        withdraw.addActionListener(this);
        image.add(withdraw);

        cancel=new JButton("Return");
        cancel.setFont(new Font("Calibri",Font.BOLD,10));
        cancel.setBounds(205,245,75,20);
        cancel.setForeground(Color.BLACK);
        cancel.addActionListener(this);
        image.add(cancel);

        setSize(500,500);
        setVisible(true);
        setLocation(400,200);

    }

    public void actionPerformed(ActionEvent ae){

        if(ae.getSource()==withdraw){
           String number=amount.getText();
           Date date=new Date();
           if(number.equals("")){
            JOptionPane.showMessageDialog(null,"Please enter amount");
           }
           else{
            try {
                Connect c=new Connect();
                String query="Insert into bank values('"+pin+"','"+date+"','Withdraw','"+number+"')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Rs."+number+"Withdrawal Successfully");
                setVisible(false);
                new Transaction(pin).setVisible(true);;
            } catch (Exception e) {
                System.out.println(e);
            }
            
           }
        }
        else if(ae.getSource()==cancel){
            setVisible(false);
            new Transaction(pin).setVisible(true);
        }
        }


    public static void main(String[] args) {
        new Withdraw("").setVisible(true);
    }
}
