package GUI.Signup;

import GUI.Login.Login;

import java.awt.*;
import javax.swing.*;


import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Signup extends JFrame implements ActionListener{


        JLabel label1, label2, label3, label4, label5, label6, label7, label8, label9, label10, label11;
        JTextField textField2, textField3, textField4, textField6, textField7, textField8, textField9, textField10, textField11;
        //JDateChooser dateChooser;
        JRadioButton r1, r2;
        JButton button1, button2;
    public Signup(){
        super("ATM SYSTEM");

        button1 = new JButton("SUBMIT");
        button2 = new JButton("BACK"); // initialize

        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
         //Welcome message
        label1 = new JLabel("WELCOME TO SIGN UP PAGE");
        label1.setForeground(Color.BLACK);
        label1.setFont(new Font("AvantGarde", Font.BOLD, 18));
        label1.setBounds(150,5,450,40);
        add(label1);

        //add NAME
        label2 = new JLabel("NAME : ");
        label2.setForeground(Color.BLACK);
        label2.setFont(new Font("AvantGarde", Font.BOLD, 14));
        label2.setBounds(30, 50, 450, 40);
        add(label2);

        textField2 = new JTextField(15);
        textField2.setBounds(160, 58, 300, 25);
        textField2.setFont(new Font("Arial", Font.BOLD,14));
        add(textField2);

        //add Father's Name
        label3 = new JLabel("FATHER'S NAME : ");
        label3.setForeground(Color.BLACK);
        label3.setFont(new Font("AvantGarde", Font.BOLD, 14));
        label3.setBounds(30, 100, 450, 40);
        add(label3);

        textField3 = new JTextField(15);
        textField3.setBounds(160, 108, 300, 25);
        textField3.setFont(new Font("Arial", Font.BOLD,14));
        add(textField3);

        //add Date of Birth
        label4 = new JLabel("DATE OF BIRTH : ");
        label4.setForeground(Color.BLACK);
        label4.setFont(new Font("AvantGarde", Font.BOLD, 14));
        label4.setBounds(30, 150, 450, 40);
        add(label4);

        textField4 = new JTextField(15);
        textField4.setBounds(160, 158, 300, 25);
        textField4.setFont(new Font("Arial", Font.BOLD,14));
        add(textField4);

    //     dateChooser = new JDateChooser();
	// //dateChooser.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
	// dateChooser.setForeground(new Color(105, 105, 105));
	// dateChooser.setBounds(160, 158, 300, 25);
    // //dateChooser.setBounds(300, 240, 400, 30);
	// add(dateChooser);
    // String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();



        //add Gender
        label5 = new JLabel("GENDER : ");
        label5.setForeground(Color.BLACK);
        label5.setFont(new Font("AvantGarde", Font.BOLD, 14));
        label5.setBounds(30, 200, 450, 40);
        add(label5);

        r1 = new JRadioButton("Male");
        r1.setFont(new Font("Raleway", Font.BOLD, 14));
        r1.setBounds(160,200,450,40);
        r1.setBackground(Color.WHITE);
        add(r1);
        
        r2 = new JRadioButton("Female");
        r2.setFont(new Font("Raleway", Font.BOLD, 14));
        r2.setBounds(250,200,450,40);
        r2.setBackground(Color.WHITE);
        add(r2);
        
        ButtonGroup groupgender = new ButtonGroup();
        groupgender.add(r1);
        groupgender.add(r2);


        //add Email
        label6 = new JLabel("EMAIL : ");
        label6.setForeground(Color.BLACK);
        label6.setFont(new Font("AvantGarde", Font.BOLD, 14));
        label6.setBounds(30, 250, 450, 40);
        add(label6);

        textField6 = new JTextField(15);
        textField6.setBounds(160, 258, 300, 25);
        textField6.setFont(new Font("Arial", Font.BOLD,14));
        add(textField6);

        //add Address
        label7 = new JLabel("ADDRESS : ");
        label7.setForeground(Color.BLACK);
        label7.setFont(new Font("AvantGarde", Font.BOLD, 14));
        label7.setBounds(30, 300, 450, 40);
        add(label7);

        textField7 = new JTextField(15);
        textField7.setBounds(160, 308, 300, 25);
        textField7.setFont(new Font("Arial", Font.BOLD,14));
        add(textField7);

        //add Address
        label8 = new JLabel("ADDRESS : ");
        label8.setForeground(Color.BLACK);
        label8.setFont(new Font("AvantGarde", Font.BOLD, 14));
        label8.setBounds(30, 300, 450, 40);
        add(label8);

        textField8 = new JTextField(15);
        textField8.setBounds(160, 308, 300, 25);
        textField8.setFont(new Font("Arial", Font.BOLD,14));
        add(textField8);

        //add City
        label9 = new JLabel("CITY : ");
        label9.setForeground(Color.BLACK);
        label9.setFont(new Font("AvantGarde", Font.BOLD, 14));
        label9.setBounds(30, 350, 450, 40);
        add(label9);

        textField9 = new JTextField(15);
        textField9.setBounds(160, 358, 300, 25);
        textField9.setFont(new Font("Arial", Font.BOLD,14));
        add(textField9);

        //add State
        label10 = new JLabel("STATE : ");
        label10.setForeground(Color.BLACK);
        label10.setFont(new Font("AvantGarde", Font.BOLD, 14));
        label10.setBounds(30, 400, 450, 40);
        add(label10);

        textField10 = new JTextField(15);
        textField10.setBounds(160, 408, 300, 25);
        textField10.setFont(new Font("Arial", Font.BOLD,14));
        add(textField10);

        //add pin code
        label11 = new JLabel("PIN CODE : ");
        label11.setForeground(Color.BLACK);
        label11.setFont(new Font("AvantGarde", Font.BOLD, 14));
        label11.setBounds(30, 450, 450, 40);
        add(label11);

        textField11 = new JTextField(15);
        textField11.setBounds(160, 458, 300, 25);
        textField11.setFont(new Font("Arial", Font.BOLD,14));
        add(textField11);

        //Submit button
        button1 = new JButton("SUBMIT");
        button1.setFont(new Font("Arial", Font.BOLD, 14));
        button1.setForeground(Color.BLACK);
        button1.setOpaque(true);
        button1.setContentAreaFilled(true); // or false to not fill
        button1.setBounds(450,550,100, 35);
        button1.addActionListener(this);
        add(button1);

        //Back button
        button2 = new JButton("BACK");
        button2.setFont(new Font("Arial", Font.BOLD, 14));
        button2.setForeground(Color.BLACK);
        button2.setOpaque(true);
        button2.setContentAreaFilled(true); // or false to not fill
        button2.setBounds(350,550,100, 35);
        button2.addActionListener(this);
        add(button2);
        
        setVisible(true);

        
    }

    public void actionPerformed(ActionEvent e){
        try{
            //submit
            if(e.getSource() == button1){
                dispose();
            }

            //Back
            else if(e.getSource() == button2){
                dispose();
                new Login(); 
            }
        }  catch(Exception E){
            E.printStackTrace();
        }
        String name = textField2.getText();
        String fname = textField3.getText();
        String dob = textField4.getText();
        String gender = null;
        if(r1.isSelected()){
            gender = "Male";
        }else if(r2.isSelected()){
            gender = "Female";
        }
        String email = textField6.getText();
        String address = textField7.getText();
        String city = textField9.getText();
        String state = textField10.getText();
        String pin = textField11.getText();

        try {
        } catch (Exception E) {
            System.out.println(E);
        }
}

}
