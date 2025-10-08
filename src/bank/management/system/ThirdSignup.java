package bank.management.system;
import javax.swing.*;
import java.sql.*;

import java.awt.*;
import java.awt.event.*;
import java.util.Random;



public class ThirdSignup extends JFrame implements ActionListener{

    JRadioButton type1, type2, type3, type4;
    JCheckBox ser1, ser2, ser3, ser4, ser5, ser6, select;
    JButton submit,cancel;
    String applicationno;

    ThirdSignup(String applicationno){
        this.applicationno=applicationno;

        setLayout(null);

        setTitle("Sign-Up Page 3");

        JLabel account=new JLabel("ACCOUNT DETAILS"); 
        account.setFont(new Font("Microsoft JhengHei UI",Font.BOLD,25));
        account.setBounds(10,50,400,40);
        add(account);

        JLabel type=new JLabel("Account type  ");
        type.setFont(new Font("Franklin Gothic Medium",Font.BOLD,20));
        type.setBounds(12,125,200,20);
        add(type);

        type1=new JRadioButton("Savings Account");
        type1.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        type1.setBounds(20,150,150,20);
        add(type1);

        type2=new JRadioButton("Fixed Deposit");
        type2.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        type2.setBounds(20,175,150,20);
        add(type2);

        type3=new JRadioButton("Current Account");
        type3.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        type3.setBounds(20,200,150,20);
        add(type3);

        type4=new JRadioButton("Reccuring Deposit Account");
        type4.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        type4.setBounds(20,225,250,20);
        add(type4);

        ButtonGroup typeGroup=new ButtonGroup();
        typeGroup.add(type1);
        typeGroup.add(type2);
        typeGroup.add(type3);
        typeGroup.add(type4);

        JLabel service=new JLabel("Services required  ");
        service.setFont(new Font("Franklin Gothic Medium",Font.BOLD,20));
        service.setBounds(12,255,200,20);
        add(service);

        ser1=new JCheckBox("Debit Card");
        ser1.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        ser1.setBounds(20,280,200,20);
        add(ser1);

        ser2=new JCheckBox("Net Banking");
        ser2.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        ser2.setBounds(20,305,200,20);
        add(ser2);

        ser3=new JCheckBox("Cheque Book");
        ser3.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        ser3.setBounds(20,330,200,20);
        add(ser3);

        ser4=new JCheckBox("Mobile Banking");
        ser4.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        ser4.setBounds(20,355,200,20);
        add(ser4);

        ser5=new JCheckBox("E-mail and SMS alert");
        ser5.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        ser5.setBounds(20,380,200,20);
        add(ser5);

        ser6=new JCheckBox("E-STATEMENT");
        ser6.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        ser6.setBounds(20,405,200,20);
        add(ser6);

        select=new JCheckBox("I hearby declare that the above entered details are correct to the best of interests");
        select.setFont(new Font("Franklin Gothic Medium",Font.ITALIC,8));
        select.setBounds(250,600,400,15);
        add(select);

        submit=new JButton("SUBMIT");
        submit.setFont(new Font("Franklin Gothic Medium",Font.ITALIC,8));
        submit.setBounds(350,620,100,15);
        submit.addActionListener(this);
        add(submit);

        cancel=new JButton("RETURN");
        cancel.setFont(new Font("Franklin Gothic Medium",Font.ITALIC,8));
        cancel.setBounds(350,640,100,15);
        cancel.addActionListener(this);
        add(cancel);
        
        setSize(800,800);
        setVisible(true);
        setLocation(250,10);

    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==submit){
            String type=null;
            if(type1.isSelected()){
                type="Savings Account";
            }
            else if(type2.isSelected()){
                type="Fixed Account";
            }
             else if(type3.isSelected()){
                type="Current Account";
            }
             else if(type4.isSelected()){
                type="Reccuring Deposit Account";
            }
            
            Random r=new Random();
            String accno=""+Math.abs((r.nextLong()%90000000L)+5040936000000000L);
            String pin=""+Math.abs((r.nextLong()%9000L)+1000L);

            String service="";
            if(ser1.isSelected()){
                service=service+" Debit Card";
            }
            if(ser2.isSelected()){
                service=service+" Net Banking";
            }
            if(ser3.isSelected()){
                service=service+" Cheque Book";
            }
            if(ser4.isSelected()){
                service=service+" Mobile Banking";
            }
            if(ser5.isSelected()){
                service=service+" E-mail and SMS alert";
            }
            if(ser6.isSelected()){
                service=service+" E-STATEMENT";
            }
            try {
            if(type.equals("")){
                JOptionPane.showMessageDialog(null,"Account type is required");
            }
            if(service.equals("")){
                JOptionPane.showMessageDialog(null,"Select service");
            }
            else{
                Connect c=new Connect();
                String query="Insert into signupthird values('"+applicationno+"','"+type+"','"+service+"')";
                String loginquery="Insert into login values('"+applicationno+"','"+accno+"','"+pin+"')";
                c.s.executeUpdate(query);
                c.s.executeUpdate(loginquery);

                JOptionPane.showMessageDialog(null,"Account No: "+ accno +"\n Pin: "+ pin);

                setVisible(false);
                new ThirdSignup(pin).setVisible(true);
            }
                
            } catch (Exception e) {
                System.out.println(e);
            }
            
        }
        else if(ae.getSource()==cancel){
                setVisible(false);
                new Login().setVisible(true);
            }

    }

    public static void main(String[] args) {
        new ThirdSignup("").setVisible(true);
    }
    
}
