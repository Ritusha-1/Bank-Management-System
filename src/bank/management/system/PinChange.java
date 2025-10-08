package bank.management.system;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.sql.*;

import javax.swing.*;

public class PinChange extends JFrame implements ActionListener{
    JPasswordField pinField,repinField;
     JButton enter,cancel;
     String pin;

    PinChange(String pin){
        this.pin=pin;
        setTitle("PinChange");
        setLayout(null);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(500,500,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,500,500);
        add(image);

        JLabel text=new JLabel("Change Pin");
        text.setFont(new Font("Calibri",Font.BOLD,15));
        text.setBounds(160,150,150,40);
        text.setForeground(Color.BLACK);
        image.add(text);

        JLabel pintext=new JLabel("Enter New Pin:");
        pintext.setFont(new Font("Calibri",Font.BOLD,8));
        pintext.setBounds(100,200,150,20);
        pintext.setForeground(Color.BLACK);
        image.add(pintext);

        pinField=new JPasswordField();
        pinField.setFont(new Font("Calibri",Font.BOLD,15));
        pinField.setBounds(160,200,150,20);
        image.add(pinField);

        JLabel repintext=new JLabel("Confirm New Pin:");
        repintext.setFont(new Font("Calibri",Font.BOLD,8));
        repintext.setBounds(100,220,150,20);
        repintext.setForeground(Color.BLACK);
        image.add(repintext);

        repinField=new JPasswordField();
        repinField.setFont(new Font("Calibri",Font.BOLD,15));
        repinField.setBounds(160,220,150,20);
        image.add(repinField);

        enter=new JButton("Submit");
        enter.setFont(new Font("Calibri",Font.BOLD,10));
        enter.setBounds(130,245,75,20);
        enter.setForeground(Color.BLACK);
        enter.addActionListener(this);
        image.add(enter);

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
    try {
        String newpin=pinField.getText();
        String repin=repinField.getText();

        if(!newpin.equals(repin)){
            JOptionPane.showMessageDialog(null,"Pin does not match");
            return;
        }

        if(ae.getSource()==enter){

        if(newpin.equals("")){
            JOptionPane.showMessageDialog(null,"Please enter new pin");
            return;
        }

        if(repin.equals("")){
            JOptionPane.showMessageDialog(null,"Please re-enter new pin");
            return;
        }

        Connect c=new Connect();
        String query1="Update bank set pin = '"+repin+"'where pin='"+pin+"'";
        String query2="Update login set pin = '"+repin+"'where pin='"+pin+"'";

        c.s.executeUpdate(query1);
        c.s.executeUpdate(query2);

        JOptionPane.showMessageDialog(null,"Pin changed successfully");
        setVisible(false);
        new Transaction(repin).setVisible(true);
    }
    else if(ae.getSource()==cancel){
    new Transaction(pin).setVisible(true);
    setVisible(false);
    }
}
 catch (Exception e) {
        System.out.println(e);
    }

}

public static void main(String[] args) {
    new PinChange("").setVisible(true);
}
}