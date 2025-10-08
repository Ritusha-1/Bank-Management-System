package bank.management.system;
import javax.swing.*;
import java.sql.*;

import java.awt.*;
import java.awt.event.*;

public class SecondSignup extends JFrame implements ActionListener{
    JTextField panTextField,adhaarTextField,occupationTextField,existsTextField;
    JButton nextPage;
    JRadioButton yes1, no1, yes2, no2;
    JComboBox state;
    String applicationno;

    SecondSignup(String applicationno){
        this.applicationno=applicationno;

        setLayout(null);

        setTitle("Sign-Up Page 2");

        JLabel information=new JLabel("ADDITIONAL INFORMATION"); 
        information.setFont(new Font("Microsoft JhengHei UI",Font.BOLD,25));
        information.setBounds(10,80,400,40);
        add(information);

        JLabel pan=new JLabel("Pan Number  ");
        pan.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        pan.setBounds(10,125,200,20);
        add(pan);

        JLabel adhaar=new JLabel("Adhaar Number  ");
        adhaar.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        adhaar.setBounds(10,150,200,20);
        add(adhaar);

        JLabel occupation=new JLabel("Occupation  ");
        occupation.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        occupation.setBounds(10,175,200,20);
        add(occupation);

        JLabel existing=new JLabel("Existing Account  ");
        existing.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        existing.setBounds(10,200,200,20);
        add(existing);

        JLabel statename=new JLabel("State  ");
        statename.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        statename.setBounds(10,225,200,20);
        add(statename);

        JLabel scitizen=new JLabel("Senior Citizen  ");
        scitizen.setFont(new Font("Franklin Gothic Medium",Font.BOLD,15));
        scitizen.setBounds(10,250,200,20);
        add(scitizen);

        panTextField=new JTextField();
        panTextField.setBounds(215,125,250,20);
        add(panTextField);

        adhaarTextField=new JTextField();
        adhaarTextField.setBounds(215,150,250,20);
        add(adhaarTextField);

        occupationTextField=new JTextField();
        occupationTextField.setBounds(215,175,250,20);
        add(occupationTextField);

        yes1=new JRadioButton("Yes");
        yes1.setBounds(215,200,80,20);
        add(yes1);

        no1=new JRadioButton("No");
        no1.setBounds(300,200,60,20);
        add(no1);

        ButtonGroup existsGroup=new ButtonGroup();
        existsGroup.add(yes1);
        existsGroup.add(no1);

        String valState[]={"Andhra Pradesh","Arunachal Pradesh","Assam","Bihar","Chattisgarh","Goa","Gujrat","Haryana","Himachal Pradesh","Jharkhand","Karnataka","Kerala","Madhya Pradesh","Maharashtra","Manipur","Meghalaya","Mizoram","Nagaland","Odisha","Punjab","Rajasthan","Sikkim","Tamil Nadu","Telangana","Tripura","Uttar Pradesh","Uttarakhand","West Bengal","Andaman and Nicobar Islands","Chandigarh","Dadra and Nagar Haveli and Daman and Diu","Delhi","Jammu and Kashmir","Ladakh","Lakshadweep","Puducherry"};
        state=new JComboBox(valState);
        state.setBounds(215,225,250,20);
        add(state);

        yes2=new JRadioButton("Yes");
        yes2.setBounds(215,250,80,20);
        add(yes2);

        no2=new JRadioButton("No");
        no2.setBounds(300,250,60,20);
        add(no2);

        ButtonGroup citizenGroup=new ButtonGroup();
        citizenGroup.add(yes2);
        citizenGroup.add(no2);

        nextPage=new JButton("Next page");
        nextPage.setBounds(700,680,80,30);
        nextPage.addActionListener(this);
        add(nextPage);


        setSize(800,800);
        setVisible(true);
        setLocation(250,10);
    }

    public void actionPerformed(ActionEvent ae){
        String pan=panTextField.getText();
        String adhaar=adhaarTextField.getText();
        String occupation=occupationTextField.getText();

        String existing=null;
        if(yes1.isSelected()){
            existing="Yes";
        }
        else if(no1.isSelected()){
            existing="No";
        }

        String statename=(String)state.getSelectedItem();

        String scitizen=null;
        if(yes2.isSelected()){
            scitizen="Yes";
        }
        else if(no2.isSelected()){
            scitizen="No";
        }

       try {
        if(pan.equals("")){
            JOptionPane.showMessageDialog(null,"Pan Number is required");
        }
        if(adhaar.equals("")){
            JOptionPane.showMessageDialog(null,"Adhaar Number is required");
        }
        if(occupation.equals("")){
            JOptionPane.showMessageDialog(null,"Occupation is required");
        }

         else{
            Connect c=new Connect();
            String query="Insert into signupsecond values('"+applicationno+"','"+pan+"','"+adhaar+"','"+occupation+"','"+existing+"','"+statename+"','"+scitizen+"')";
            c.s.executeUpdate(query);


            setVisible(false);
            new ThirdSignup(applicationno).setVisible(true);
        }
       } catch (Exception e) {
        System.out.println(e);
       }
    }

    public static void main(String[] args) {
        new SecondSignup("").setVisible(true);
        
    }

}