package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class MiniStatement extends JFrame implements ActionListener {

    JButton exit;
    JTextArea mini;   

    MiniStatement(String pinnumber) {
        super("Mini Statement");

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(400, 600);
        setLocation(20, 20);

        JLabel bank = new JLabel("Indian Bank");
        bank.setBounds(150, 20, 200, 20);
        bank.setFont(new Font("System", Font.BOLD, 16));
        add(bank);

        JLabel card = new JLabel();
        card.setBounds(20, 60, 350, 20);
        add(card);

        mini = new JTextArea();
        mini.setEditable(false);
        mini.setFont(new Font("System", Font.PLAIN, 12));

      
        JScrollPane scrollPane = new JScrollPane(mini);
        scrollPane.setBounds(20, 100, 350, 300);
        add(scrollPane);

        JLabel balance = new JLabel();
        balance.setBounds(20, 420, 350, 20);
        add(balance);

        
        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("SELECT * FROM login WHERE pinnumber = '" + pinnumber + "'");
            if (rs.next()) {
                String cardNumber = rs.getString("cardnumber");
                card.setText("Card Number: " + cardNumber.substring(0, 4) + "XXXXXXXX" + cardNumber.substring(12));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

       
        try {
            Conn conn = new Conn();
            int bal = 0;
            ResultSet rs = conn.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pinnumber + "'");
            while (rs.next()) {
                String date = rs.getString("date");
                String type = rs.getString("type");
                String amount = rs.getString("amount");

                mini.append(date + "   " + type + "   Rs. " + amount + "\n");

                
                if (type.equalsIgnoreCase("Deposit")) {
                    bal += Integer.parseInt(amount);
                } else {
                    bal -= Integer.parseInt(amount);
                }
            }

            balance.setText("Current Balance: Rs " + bal);

        } catch (Exception e) {
            e.printStackTrace();
        }

       
        exit = new JButton("Exit");
        exit.setBounds(140, 500, 100, 30);
        exit.addActionListener(this);
        add(exit);
    }

    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new MiniStatement("").setVisible(true);
    }
}
