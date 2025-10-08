package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MiniStatement extends JFrame{
    String pin;
    JLabel mini,bank,acc,balance;

    MiniStatement(String pin){
        this.pin=pin;
        setTitle("MiniStatement");
        setLayout(null);

        mini=new JLabel();
        mini.setBounds(60,200,500,100);
        add(mini);

        bank=new JLabel("Bank Of India");
        bank.setFont(new Font("Calibri",Font.BOLD,25));
        bank.setBounds(160, 50, 150, 25);
        bank.setForeground(Color.BLACK);
        add(bank);

        acc=new JLabel();
        acc.setFont(new Font("Calibri",Font.BOLD,10));
        acc.setBounds(150, 85, 200, 20);
        acc.setForeground(Color.BLACK);
        add(acc);

        balance=new JLabel();
        balance.setFont(new Font("Calibri",Font.BOLD,15));
        balance.setBounds(120, 160, 300, 20);
        balance.setForeground(Color.BLACK);
        add(balance);

        try {
            Connect c=new Connect();
            ResultSet result=c.s.executeQuery("Select * from login where pin = '"+pin+"' ");
            while(result.next()){
                acc.setText("Account Number:  "+result.getString("accno").substring(0, 4)+ "XXXXXXXX" +result.getString("accno").substring(12));
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        try {
            Connect c=new Connect();
            int bal=0;
            ResultSet result=c.s.executeQuery("Select * from bank where pin = '"+pin+"' ");
            while(result.next()){
                mini.setText(mini.getText()+ "<html>" +result.getString("date")+"&nbsp:&nbsp:&nbsp:&nbsp:&nbsp:"+result.getString("type")+"&nbsp:&nbsp:&nbsp:&nbsp:&nbsp&nbsp:&nbsp:&nbsp:&nbsp:&nbsp:"+result.getString("amount")+"<br><br><html>");
                if(result.getString("type").equals("Deposit")){
                    bal+=Integer.parseInt(result.getString("amount"));
                }
                else{
                    bal-=Integer.parseInt(result.getString("amount"));
                }
            }
            balance.setText("Current account balance is Rs"+bal);
        } catch (Exception e) {
            System.out.println(e);
        }

        setSize(500,500);
        setVisible(true);
        setLocation(400,200);

    }

    public static void main(String[] args) {
        new MiniStatement("").setVisible(true);
    }
    
}
