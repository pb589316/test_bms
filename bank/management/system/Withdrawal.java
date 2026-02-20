
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;


public class Withdrawal extends JFrame implements ActionListener{

    JTextField amount;
    String pinnumber;
    JButton Withdraw,back;
    
    Withdrawal(String pinnumber){
        this.pinnumber=pinnumber;
 
        setLayout(null);

     
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon/atm1.png"));
        Image i2=i1.getImage().getScaledInstance(850, 850,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image =new JLabel(i3);
        image.setBounds(0,0,850,850);
        add(image);
        
        JLabel text =new JLabel ("Enter the Amount you want to Deposit");
        text.setBounds(180,300,700,20);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,16));
        image.add(text);
        
        amount =new JTextField();
        amount.setFont(new Font("Railway",Font.BOLD,22));
        amount.setBounds(180,350,290,25);
        add(amount);
       
        Withdraw=new JButton("Withdraw");
        Withdraw.setBounds(340,485,150,30);
        Withdraw.addActionListener(this);
        image.add(Withdraw);
        
        
        back=new JButton("Back");
        back.setBounds(340,520,150,30);
        back.addActionListener(this);
        image.add(back);
                
        
        
        
        setSize(850,850);
        setLocation(250,0);
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae){
        
        if(ae.getSource()==Withdraw){
            String number = amount.getText();
            Date date=new Date();
            if(number.equals("")){
             JOptionPane.showMessageDialog(null,"Please Enter the amount you want to Withdraw");
            }else{
                try{
                Conn conn=new Conn();
                String query="insert into bank values('"+pinnumber+"','"+date+"','Withdrawal','"+number+"')";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Rs "+number+" Withdraw Successfully");
                setVisible(false);
                new Transaction(pinnumber).setVisible(true);
            }catch(Exception e){
                System.out.println(e);

            }
          }
        }else if (ae.getSource()==back){
                setVisible(false);
                new Transaction(pinnumber).setVisible(true);
            
            }
    }
    public static void main(String args[]) {
        new Withdrawal("");
    }
}
