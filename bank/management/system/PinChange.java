
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class PinChange extends JFrame implements ActionListener{
    JPasswordField pin, repin;
    JButton back,change;
    String pinnumber;
    
    
    PinChange (String pinnumber) {
        this.pinnumber=pinnumber;
        setLayout(null);
        
        
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon/atm1.png"));
        Image i2=i1.getImage().getScaledInstance(850, 850,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image =new JLabel(i3);
        image.setBounds(0,0,850,850);
        add(image);
   
        JLabel text =new JLabel ("CHANGE YOUR PIN");
        text.setBounds(250,300,700,35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,16));
        image.add(text);
        
        JLabel pintext =new JLabel ("NEW PIN");
        pintext.setBounds(165,340,180,25);
        pintext.setForeground(Color.WHITE);
        pintext.setFont(new Font("System",Font.BOLD,16));
        image.add(pintext);
        
        pin=new JPasswordField();
        pin.setBounds(330,345,160,25);
        pin.setFont(new Font("Raleway",Font.BOLD,25));
        image.add(pin);
        
     
        JLabel repintext =new JLabel ("RE-ENTER NEW PIN");
        repintext.setBounds(165,380,180,25);
        repintext.setForeground(Color.WHITE);
        repintext.setFont(new Font("System",Font.BOLD,16));
        image.add(repintext);
        
        
        repin=new JPasswordField();
        repin.setBounds(330,380,160,25);
        repin.setFont(new Font("Raleway",Font.BOLD,25));
        image.add(repin);
        
        
        change =new JButton("CHANGE");
        change.setBounds(335,485,150,30);
        change.addActionListener(this);
        image.add(change);
        
        
        back =new JButton("BACK");
        back.setBounds(335,520,150,30);
        back.addActionListener(this);
        image.add(back);
        
        
        setSize(850,850);
        setLocation(250,0);
        setVisible(true);
       
        
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==change){
            
        try{
            String npin=pin.getText();
            String rpin=repin.getText();
            
            if(!npin.equals(rpin)){
                
                JOptionPane.showMessageDialog(null,"Entered PIN does not match");
                return;
            }
            
            if(npin.equals("")){
                JOptionPane.showMessageDialog(null,"Please enter new PIN");
            return;
           }
            
            if(rpin.equals("")){
              JOptionPane.showMessageDialog(null,"Please Re-enter PIN");
            return;  
            }
            
            Conn conn=new Conn();
            String query1 ="update bank set pin='"+rpin+"' where pin='"+pinnumber+"'";
            String query2 ="update login set pin='"+rpin+"' where pin='"+pinnumber+"'";
            String query3 ="update signupthree set pin='"+rpin+"' where pin='"+pinnumber+"'";
            
            conn.s.executeUpdate(query1);
            conn.s.executeUpdate(query2);
            conn.s.executeUpdate(query3);
            
            JOptionPane.showMessageDialog(null,"PIN changed successfully");
            
            setVisible(false);
            new Transaction(rpin).setVisible(true);

            
        }catch(Exception e){
            System.out.println(e);
       }
     }else{
            setVisible(false);
            new Transaction(pinnumber).setVisible(true);
        }
  }
    public static void main(String args[]) {
        
        new PinChange("").setVisible(true);
    }
    
}
