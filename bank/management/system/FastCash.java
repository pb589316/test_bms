
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener{
    
    JButton deposit,withdrawal,ministatement,pinchange,fastcash,balanceinquiry,exit;
    String pinnumber;

    FastCash(String pinnumber){
        this.pinnumber=pinnumber;
        setLayout(null);
        
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon/atm1.png"));
        Image i2=i1.getImage().getScaledInstance(850, 850,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image =new JLabel(i3);
        image.setBounds(0,0,850,850);
        add(image);
        
        JLabel text =new JLabel ("SELECT WITHDRAWAL AMOUNT");
        text.setBounds(215,300,700,35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,16));
        image.add(text);
        
        
        deposit=new JButton("Rs 100");
        deposit.setBounds(160,425,150,30);
        deposit.addActionListener(this);
        image.add(deposit);
        
        withdrawal=new JButton("Rs 500");
        withdrawal.setBounds(335,425,150,30);
        withdrawal.addActionListener(this);
        image.add(withdrawal);
        
        fastcash=new JButton("Rs 1000");
        fastcash.setBounds(160,460,150,30);
        fastcash.addActionListener(this);        
        image.add(fastcash);
        
        ministatement=new JButton("Rs 2000");
        ministatement.setBounds(335,460,150,30);
        ministatement.addActionListener(this);
        image.add(ministatement);
        
        pinchange=new JButton("Rs 5000");
        pinchange.setBounds(160,495,150,30);
        pinchange.addActionListener(this);
        image.add(pinchange);

        balanceinquiry=new JButton("RS 10000");
        balanceinquiry.setBounds(335,495,150,30);
        balanceinquiry.addActionListener(this);
        image.add(balanceinquiry);

        exit=new JButton("BACK");
        exit.setBounds(335,530,150,30);
        exit.addActionListener(this);
        image.add(exit);

               
        
        
        setSize(850,850);
        setLocation(250,0);
        setVisible(true);
        
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==exit){
        setVisible(false);
        new Transaction(pinnumber).setVisible(true);
    }else {
       String amount=((JButton)ae.getSource()).getText().substring(3);
       Conn c=new Conn();
       try{
           ResultSet rs = c.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
           int balance=0;
           while(rs.next()){
               if (rs.getString("type").equals("Deposit")){    
               balance +=Integer.parseInt(rs.getString("amount"));
             }else{
                   balance-=Integer.parseInt(rs.getString("amount"));
               }
           }    
           if(ae.getSource()!=exit && balance<Integer.parseInt(amount)){
               JOptionPane.showMessageDialog(null,"Insufficient Balance");
               return;
           }
           Date date=new Date();
           String query="insert into bank values('"+pinnumber+"','"+date+"','Withdrawal','"+amount+"')";
           c.s.executeUpdate(query);
           JOptionPane.showMessageDialog(null,"Rs "+amount+" Debited Successfully");
           
           setVisible(false);
           new Transaction(pinnumber).setVisible(true);
           
       }catch(Exception e){
           System.out.println(e);
           
           }
        }
    }
    public static void main(String args[]) {
        new FastCash("");
    }
}
