package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;


public class Transaction extends JFrame implements ActionListener{
    JButton deposit,fastcash,withdraw,ministatement,pinchange,balance,exit;
    String pin;
    JLabel text;

    Transaction(String pin){
        this.pin=pin;

        setTitle("Transaction");
        setLayout(null);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(500,500,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,500,500);
        add(image);

        text=new JLabel("SELECT TRANSACTION");
        text.setFont(new Font("Calibri",Font.BOLD,10));
        text.setBounds(160,120,150,40);
        text.setForeground(Color.BLACK);
        image.add(text);

        deposit=new JButton("Deposit");
        deposit.setFont(new Font("Calibri",Font.BOLD,10));
        deposit.setBounds(90,218,100,20);
        deposit.setForeground(Color.BLACK);
        deposit.addActionListener(this);
        image.add(deposit);
        
        fastcash=new JButton("Fast Cash");
        fastcash.setFont(new Font("Calibri",Font.BOLD,10));
        fastcash.setBounds(90,238,100,20);
        fastcash.setForeground(Color.BLACK);
        fastcash.addActionListener(this);
        image.add(fastcash);

        withdraw=new JButton("Withdraw");
        withdraw.setFont(new Font("Calibri",Font.BOLD,10));
        withdraw.setBounds(220,218,100,20);
        withdraw.setForeground(Color.BLACK);
        withdraw.addActionListener(this);
        image.add(withdraw);

        ministatement=new JButton("Mini Statement");
        ministatement.setFont(new Font("Calibri",Font.BOLD,10));
        ministatement.setBounds(220,238,100,20);
        ministatement.setForeground(Color.BLACK);
        ministatement.addActionListener(this);
        image.add(ministatement);

        pinchange=new JButton("Change Pin");
        pinchange.setFont(new Font("Calibri",Font.BOLD,10));
        pinchange.setBounds(220,258,100,20);
        pinchange.setForeground(Color.BLACK);
        pinchange.addActionListener(this);
        image.add(pinchange);

        balance=new JButton("Balance");
        balance.setFont(new Font("Calibri",Font.BOLD,10));
        balance.setBounds(90,258,100,20);
        balance.setForeground(Color.BLACK);
        balance.addActionListener(this);
        image.add(balance);

        exit=new JButton("Exit");
        exit.setFont(new Font("Calibri",Font.BOLD,10));
        exit.setBounds(220,278,100,20);
        exit.setForeground(Color.BLACK);
        exit.addActionListener(this);
        image.add(exit);

        setSize(500,500);
        setVisible(true);
        setLocation(400,200);

    }

     public void actionPerformed(ActionEvent ae){

        if(ae.getSource()==exit){
            System.exit(0);
        } 
        else if(ae.getSource()==deposit){
            setVisible(false);
            new Deposit(pin).setVisible(true);
        }   
        else if(ae.getSource()==withdraw){
            setVisible(false);
            new Withdraw(pin).setVisible(true);
        } 
        else if(ae.getSource()==fastcash){
            setVisible(false);
            new FastCash(pin).setVisible(true);
        }
        else if(ae.getSource()==pinchange){
            setVisible(false);
            new PinChange(pin).setVisible(true);
        }  
        else if(ae.getSource()==balance){
            setVisible(false);
            new Balance(pin).setVisible(true);
        }
        else if(ae.getSource()==ministatement){
            setVisible(false);
            new MiniStatement(pin).setVisible(true);
        }      
        }

    
    public static void main(String[] args) {
        new Transaction("");
    }
}
