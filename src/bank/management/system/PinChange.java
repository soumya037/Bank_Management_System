package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PinChange extends JFrame implements ActionListener{
    
    JPasswordField pin,rpin;
    JButton change,back;
    String pinnumber;
    PinChange(String pinnumber){
        this.pinnumber= pinnumber;
        setLayout(null);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image= new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);
        
        JLabel text= new JLabel("Change Your Pin");
        text.setBounds(270, 310, 700, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);
        
        JLabel pintext= new JLabel("New PIN:");
        pintext.setBounds(170, 350, 180, 20);
        pintext.setForeground(Color.WHITE);
        pintext.setFont(new Font("System", Font.BOLD, 14));
        image.add(pintext);
        
        pin= new JPasswordField();
        pin.setFont(new Font("Raleway", Font.BOLD, 25));
        pin.setBounds(310, 350, 200, 20);
        image.add(pin);
        
        JLabel repintext= new JLabel("Re-Enter New PIN:");
        repintext.setBounds(170, 380, 180, 20);
        repintext.setForeground(Color.WHITE);
        repintext.setFont(new Font("System", Font.BOLD, 14));
        image.add(repintext);
        
        rpin= new JPasswordField();
        rpin.setFont(new Font("Raleway", Font.BOLD, 25));
        rpin.setBounds(310, 380, 200, 20);
        image.add(rpin);
        
        change= new JButton("Change");
        change.setBounds(355, 490, 150, 30);
        change.addActionListener(this);
        image.add(change);
        
        back= new JButton("Back");
        back.setBounds(355, 527, 150, 30);
        back.addActionListener(this);
        image.add(back);
        
        setSize(900,900);
        setLocation(300,0);
        setUndecorated(true); 
        setVisible(true);
        
        
    }
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource()== change){
            
        try{
            String npin=pin.getText();
            String repin=rpin.getText();
            if(!npin.equals(repin)){
                JOptionPane.showMessageDialog(null," Entered Pin doesnot Matched");
                return;
            }
             if(npin.equals("")){
                JOptionPane.showMessageDialog(null," Please enter new PIN");
                return;
            }
            if(repin.equals("")){
                JOptionPane.showMessageDialog(null," Please re-enter new PIN");
                return;
            }
            Conn conn= new Conn();
            String query1 = "update bank set pin = '"+repin+"' where pin = '"+pinnumber+"'";
            String query2 = "update login set pinnumber = '"+repin+"' where pinnumber = '"+pinnumber+"'";
            String query3 = "update signupThree set pin = '"+repin+"' where pin = '"+pinnumber+"'";            
            conn.s.executeUpdate(query1);
            conn.s.executeUpdate(query2);
            conn.s.executeUpdate(query3);
            
            JOptionPane.showMessageDialog(null,"PIN Changed Successfully");
            setVisible(false);
            new Transactions(repin).setVisible(true);
        } catch(Exception e){
            System.out.println(e);
        }
      } else if(ae.getSource()== back){
          setVisible(false);
          new Transactions(pinnumber).setVisible(true);
      }
    }
     public static void main(String args[]){
        new PinChange("").setVisible(true);
    }
}
