package bank.management.system;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;
import javax.swing.*;


public class FastCash extends JFrame implements ActionListener{
    JButton hundred,fhundred,thousand,tthousand,fthousand,tenthousand,back;
    String pin;

    FastCash(String pin){
        this.pin=pin;

        setTitle("FastCash");
        setLayout(null);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(500,500,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,500,500);
        add(image);

        JLabel text=new JLabel("SELECT WITHDRAWAL AMOUNT");
        text.setFont(new Font("Calibri",Font.BOLD,10));
        text.setBounds(160,120,150,40);
        text.setForeground(Color.BLACK);
        image.add(text);

        hundred=new JButton("100");
        hundred.setFont(new Font("Calibri",Font.BOLD,10));
        hundred.setBounds(90,218,100,20);
        hundred.setForeground(Color.BLACK);
        hundred.addActionListener(this);
        image.add(hundred);
        
        fhundred=new JButton("500");
        fhundred.setFont(new Font("Calibri",Font.BOLD,10));
        fhundred.setBounds(220,218,100,20);
        fhundred.setForeground(Color.BLACK);
        fhundred.addActionListener(this);
        image.add(fhundred);

        thousand=new JButton("1000");
        thousand.setFont(new Font("Calibri",Font.BOLD,10));
        thousand.setBounds(90,238,100,20);
        thousand.setForeground(Color.BLACK);
        thousand.addActionListener(this);
        image.add(thousand);

        tthousand=new JButton("2000");
        tthousand.setFont(new Font("Calibri",Font.BOLD,10));
        tthousand.setBounds(220,238,100,20);
        tthousand.setForeground(Color.BLACK);
        tthousand.addActionListener(this);
        image.add(tthousand);

        fthousand=new JButton("5000");
        fthousand.setFont(new Font("Calibri",Font.BOLD,10));
        fthousand.setBounds(90,258,100,20);
        fthousand.setForeground(Color.BLACK);
        fthousand.addActionListener(this);
        image.add(fthousand);

        tenthousand=new JButton("10000");
        tenthousand.setFont(new Font("Calibri",Font.BOLD,10));
        tenthousand.setBounds(220,258,100,20);
        tenthousand.setForeground(Color.BLACK);
        tenthousand.addActionListener(this);
        image.add(tenthousand);

        back=new JButton("Back");
        back.setFont(new Font("Calibri",Font.BOLD,10));
        back.setBounds(220,278,100,20);
        back.setForeground(Color.BLACK);
        back.addActionListener(this);
        image.add(back);

        setSize(500,500);
        setVisible(true);
        setLocation(400,200);

    }

     public void actionPerformed(ActionEvent ae){

        if(ae.getSource()==back){
            setVisible(false);
            new Transaction(pin).setVisible(true);
        } 
        else{
            String amount= ((JButton)ae.getSource()).getText().substring(0);
            Connect c=new Connect();
            try {
                ResultSet rupees=c.s.executeQuery("Select * from bank where pin = '"+pin+"' ");
                int balance=0;
                while(rupees.next()){
                    if(rupees.getString("type").equals("Deposit")){
                        balance+=Integer.parseInt(rupees.getString("amount"));
                    }
                    else{
                        balance-=Integer.parseInt(rupees.getString("amount"));
                    }
                }

                 if(ae.getSource()!=back && balance<Integer.parseInt(amount)){
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    return;
                 } 

                 Date date=new Date();
                 String query="Insert into bank values('"+pin+"','"+date+"','Withdraw','"+amount+"')";
                 c.s.executeUpdate(query);
                 JOptionPane.showMessageDialog(null, "Rs."+amount+"Debited Successfully");
                 setVisible(false);
                 new Transaction(pin).setVisible(true);

            } catch (Exception e) {
                System.out.println(e);
            }
          
        }   
        }

    
    public static void main(String[] args) {
        new FastCash("").setVisible(true);
    }
}