package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Balance extends JFrame implements ActionListener{
    JButton back;
    String pin;
    Balance(String pin){
        this.pin=pin;
        setTitle("Balance");
        setLayout(null);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(500,500,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,500,500);
        add(image);

        back=new JButton("Return");
        back.setFont(new Font("Calibri",Font.BOLD,10));
        back.setBounds(160,245,75,20);
        back.setForeground(Color.BLACK);
        back.addActionListener(this);
        image.add(back);

        Connect c=new Connect();
        int balance=0;
        try {
            ResultSet rupees=c.s.executeQuery("Select * from bank where pin = '"+pin+"' ");
            while(rupees.next()){
                if(rupees.getString("type").equals("Deposit")){
                    balance+=Integer.parseInt(rupees.getString("amount"));
                }
                else{
                        balance-=Integer.parseInt(rupees.getString("amount"));
                }
            }
        }
        catch(Exception e){
            System.out.println(e);
        }

        JLabel text=new JLabel("Current Balance: Rs"+balance);
        text.setFont(new Font("Calibri",Font.BOLD,15));
        text.setBounds(120,150,250,40);
        text.setForeground(Color.BLACK);
        image.add(text);

        setSize(500,500);
        setVisible(true);
        setLocation(400,200);

    }

    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Transaction(pin).setVisible(true);
    }
    public static void main(String[] args) {
        new Balance("").setVisible(true);
    }
}
