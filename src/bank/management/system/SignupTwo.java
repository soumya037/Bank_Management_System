package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignupTwo extends JFrame implements ActionListener {
    JTextField pan, aadhar;
    JButton next;
    JRadioButton syes,sno,eyes,eno;
    JComboBox religion, category, income, occupation, education;
    String formno;
    SignupTwo(String formno) {
         this.formno = formno;
        setLayout(null);
        
        

        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2"+ formno);

        JLabel additioanlDetails = new JLabel("Page 2: Additional Details");
        additioanlDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        additioanlDetails.setBounds(290, 80, 400, 30);
        add(additioanlDetails);

        JLabel rel = new JLabel("Religion: ");
        rel.setFont(new Font("Raleway", Font.BOLD, 20));
        rel.setBounds(100, 140, 100, 30);
        add(rel);
        
        String valReligion[]={"Hindu","Muslim","Sikh","Cristian","Others"};
        religion= new JComboBox(valReligion);
        religion.setBounds(300, 140, 400, 30);
        religion.setBackground(Color.WHITE);
        add(religion);

        
        JLabel cate = new JLabel("Category: ");
        cate.setFont(new Font("Raleway", Font.BOLD, 20));
        cate.setBounds(100, 190, 200, 30);
        add(cate);
        
        String valCategory[]={"OBC","SC","ST","General","Others"};
        category= new JComboBox(valCategory);
        category.setBounds(300, 190, 400, 30);
        category.setBackground(Color.WHITE);
        add(category);


        JLabel inc = new JLabel("Income: ");
        inc.setFont(new Font("Raleway", Font.BOLD, 20));
        inc.setBounds(100, 240, 200, 30);
        add(inc);
        
        String incomeCategory[]={"Null","< 1,50,000 ","< 2,50,000","< 5,00,000","Upto 10,00,000"};
        income= new JComboBox(incomeCategory);
        income.setBounds(300, 240, 400, 30);
        income.setBackground(Color.WHITE);
        add(income);
        
        JLabel edu = new JLabel("Educational");
        edu.setFont(new Font("Raleway", Font.BOLD, 20));
        edu.setBounds(100, 290, 150, 30);
        add(edu);

        JLabel quali = new JLabel("Qualification: ");
        quali.setFont(new Font("Raleway", Font.BOLD, 20));
        quali.setBounds(100, 320, 400, 30);
        add(quali);
        
        String educationalValues[]={"Non-Graduation","Graduation","Post-Graduation","Doctrate","Others"};
        education= new JComboBox(educationalValues);
        education.setBounds(300, 320, 400, 30);
        education.setBackground(Color.WHITE);
        add(education);

        JLabel occu = new JLabel("Occupation: ");
        occu.setFont(new Font("Raleway", Font.BOLD, 20));
        occu.setBounds(100, 390, 400, 30);
        add(occu);

        String occupationValues[]={"Salaried","Self-Empolyed","Business","Student","Retired","Others"};
        occupation= new JComboBox(occupationValues);
        occupation.setBounds(300, 390, 400, 30);
        occupation.setBackground(Color.WHITE);
        add(occupation);


        JLabel address = new JLabel("PAN Number: ");
        address.setFont(new Font("Raleway", Font.BOLD, 20));
        address.setBounds(100, 440, 150, 30);
        add(address);

        pan = new JTextField();
        pan.setFont(new Font("Raleway", Font.BOLD, 14));
        pan.setBounds(300, 440, 400, 30);
        add(pan);

        JLabel city = new JLabel("Aadhar Number: ");
        city.setFont(new Font("Raleway", Font.BOLD, 20));
        city.setBounds(100, 490, 200, 30);
        add(city);

        aadhar= new JTextField();
        aadhar.setFont(new Font("Raleway", Font.BOLD, 14));
        aadhar.setBounds(300, 490, 400, 30);
        add(aadhar);

        JLabel sc = new JLabel("Senior Citizen: ");
        sc.setFont(new Font("Raleway", Font.BOLD, 20));
        sc.setBounds(100, 540, 150, 30);
        add(sc);
        
        syes= new JRadioButton("Yes");
        syes.setBounds(300, 540, 100, 30);
        syes.setBackground(Color.WHITE);
        add(syes);

        sno = new JRadioButton("No");
        sno.setBounds(450, 540, 100, 30);
        sno.setBackground(Color.WHITE);
        add(sno);

        ButtonGroup seniorgroup = new ButtonGroup();
        seniorgroup.add(syes);
        seniorgroup.add(sno);


        JLabel pincode = new JLabel("Existing Account: ");
        pincode.setFont(new Font("Raleway", Font.BOLD, 20));
        pincode.setBounds(100, 590, 200, 30);
        add(pincode);

        eyes= new JRadioButton("Yes");
        eyes.setBounds(300, 590, 100, 30);
        eyes.setBackground(Color.WHITE);
        add(eyes);

        eno = new JRadioButton("No");
        eno.setBounds(450, 590, 100, 30);
        eno.setBackground(Color.WHITE);
        add(eno);

        ButtonGroup accountgroup = new ButtonGroup();
        accountgroup.add(eyes);
        accountgroup.add(eno);

        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBounds(620, 630, 80, 30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.WHITE);
        setSize(800, 800);
        setLocation(350, 10);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String Formno = formno;
        String sreligion = (String) religion.getSelectedItem();
        String scategory = (String) category.getSelectedItem();
        String sincome = (String) income.getSelectedItem();
        String seducation = (String) education.getSelectedItem();
        String soccupation = (String) occupation.getSelectedItem();

        String seniorcitizen = null;
        if (syes.isSelected()) {
            seniorcitizen = "Yes";
        } else if (sno.isSelected()) {
            seniorcitizen = "No";
        }

        String existingaccount = null;
        if (eyes.isSelected()) {
            existingaccount= "Yes";
        } else if (eno.isSelected()) {
            existingaccount = "No";
        }
        String span= pan.getText();
        String saadhar = aadhar.getText();
        try {
                Conn c = new Conn();
                String query = "INSERT INTO signuptwo VALUES('" + formno + "','" + sreligion + "','" + scategory + "','" + sincome + "','" + seducation + "','" + soccupation+ "','" + span+ "','" + saadhar + "','" + seniorcitizen + "','" + existingaccount + "')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Data Inserted Successfully");
                
                setVisible(false);
                new SignupThree(formno).setVisible(true);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String args[]) {
        new SignupTwo("");
    }
}
