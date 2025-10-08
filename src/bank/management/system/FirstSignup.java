package bank.management.system;
import javax.swing.*;

import java.awt.Font;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;
import java.sql.*;


public class FirstSignup extends JFrame implements ActionListener{

    long r1;
    JTextField nameTextField,fathernameTextField,phoneTextField,emailTextField;
    JDateChooser dobChooser;
    JButton nextPage;
    JRadioButton female,male,nonbinary;
    JLabel applicationno,credentials,name,fathername,phone,email,dob,gender;

    FirstSignup(){

        setLayout(null);

        setTitle("Sign-Up Page 1");

        Random r=new Random();
        r1=Math.abs((r.nextLong()%9000L)+1000L);


        applicationno=new JLabel("Application Number :  "+r1); 
        applicationno.setFont(new Font("Microsoft JhengHei UI",Font.BOLD,20));
        applicationno.setBounds(10,20,400,40);
        add(applicationno);

        credentials=new JLabel("PERSONAL DETAILS"); 
        credentials.setFont(new Font("Microsoft JhengHei UI",Font.BOLD,25));
        credentials.setBounds(10,80,400,40);
        add(credentials);

        name=new JLabel("Name  ");
        name.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        name.setBounds(10,125,200,20);
        add(name);

        fathername=new JLabel("Father's Name  ");
        fathername.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        fathername.setBounds(10,150,200,20);
        add(fathername);

        phone=new JLabel("Mobile Number  ");
        phone.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        phone.setBounds(10,175,200,20);
        add(phone);

        email=new JLabel("Email ID  ");
        email.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        email.setBounds(10,200,200,20);
        add(email);

        dob=new JLabel("Date of Birth  ");
        dob.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        dob.setBounds(10,225,200,20);
        add(dob);

        gender=new JLabel("Gender  ");
        gender.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        gender.setBounds(10,250,200,20);
        add(gender);

        nameTextField=new JTextField();
        nameTextField.setBounds(215,125,250,20);
        add(nameTextField);

        fathernameTextField=new JTextField();
        fathernameTextField.setBounds(215,150,250,20);
        add(fathernameTextField);

        phoneTextField=new JTextField();
        phoneTextField.setBounds(215,175,250,20);
        add(phoneTextField);

        emailTextField=new JTextField();
        emailTextField.setBounds(215,200,250,20);
        add(emailTextField);

        dobChooser=new JDateChooser();
        dobChooser.setBounds(215,225,250,20);
        add(dobChooser);

        female=new JRadioButton("female");
        female.setBounds(215,250,80,20);
        add(female);

        male=new JRadioButton("male");
        male.setBounds(300,250,60,20);
        add(male);

        nonbinary=new JRadioButton("non-binary");
        nonbinary.setBounds(365,250,100,20);
        add(nonbinary);

        ButtonGroup gendeGroup=new ButtonGroup();
        gendeGroup.add(female);
        gendeGroup.add(male);
        gendeGroup.add(nonbinary);


        nextPage=new JButton("Next page");
        nextPage.setBounds(700,680,80,30);
        nextPage.addActionListener(this);
        add(nextPage);


        setSize(800,800);
        setVisible(true);
        setLocation(250,10);
    }

    public void actionPerformed(ActionEvent ae){
        String applicationno=""+r1;
        String name=nameTextField.getText();
        String fathername=fathernameTextField.getText();
        String phone=phoneTextField.getText();
        String email=emailTextField.getText();
        String dob=((JTextField) dobChooser.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if(male.isSelected()){
            gender="Male";
        }
        else if(female.isSelected()){
            gender="Female";
        }
        else if(nonbinary.isSelected()){
            gender="Non-Binary";
        }
       try {
        if(name.equals("")){
            JOptionPane.showMessageDialog(null,"Name is required");
        }
        if(fathername.equals("")){
            JOptionPane.showMessageDialog(null,"Father's name is required");
        }
        if(phone.equals("")){
            JOptionPane.showMessageDialog(null,"Phone number is required");
        }
        if(email.equals("")){
            JOptionPane.showMessageDialog(null,"Email Id is required");
        }
        if(dob.equals("")){
            JOptionPane.showMessageDialog(null,"Date of birth is required");
        }
         else{
            Connect c=new Connect();
            String query="Insert into signupsecond values('"+applicationno+"','"+name+"','"+fathername+"','"+phone+"','"+email+"','"+dob+"','"+gender+"')";
            c.s.executeUpdate(query);


            setVisible(false);
            new SecondSignup(applicationno).setVisible(true);

        }
       } catch (Exception e) {
        System.out.println(e);
       }
    }

    public static void main(String[] args) {
        new FirstSignup().setVisible(true);
        
    }
}
