package GUI.Login;
import javax.swing.*;

import GUI.Home.Home;
import GUI.Signup.Signup;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Login extends JFrame implements ActionListener{
    JLabel label1, label2, label3;
    JTextField textField2;
    JPasswordField passwordField3;

    JButton button1,button2,button3;
    public Login() {
        //User interface
        super("ATM SYSTEM");

        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        //Backround Image(ATM)
        ImageIcon i1 = new ImageIcon("Image/ATMPic.jpg");
        Image i2 = i1.getImage().getScaledInstance(900, 700, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image1 = new JLabel(i3);
        image1.setBounds(0, 0, 900, 700);
        add(image1);

        //Login Interface

        //Welcome message
        label1 = new JLabel("WELCOME TO ATM");
        label1.setForeground(Color.GREEN);
        label1.setFont(new Font("AvantGarde", Font.BOLD, 28));
        label1.setBounds(190,170,450,40);
        add(label1);

        //Card no
        label2 = new JLabel("Card No : ");
        label2.setFont(new Font("Ralway", Font.BOLD, 22));
        label2.setForeground(Color.WHITE);
        label2.setBounds(180,250,375,30);
        add(label2);

        //addText in Card no
        textField2 = new JTextField(15);
        textField2.setBounds(290,250,190,30);
        textField2.setFont(new Font("Arial", Font.BOLD,10));
        add(textField2);

        //PIN
        label3 = new JLabel("PIN : ");
        label3.setFont(new Font("Ralway", Font.BOLD, 22));
        label3.setForeground(Color.WHITE);
        label3.setBounds(180,310,375,30);
        add(label3);

        //addText in PIN
        passwordField3 = new JPasswordField(15);
        passwordField3.setBounds(290,310,190,30);
        passwordField3.setFont(new Font("Arial", Font.BOLD, 10));
        add(passwordField3);

        //SIGN In Button
        button1 = new JButton("SIGN IN");
        button1.setFont(new Font("Arial", Font.BOLD, 14));
        button1.setForeground(Color.BLUE);
        button1.setBackground(Color.GREEN);
        button1.setOpaque(true);
        button1.setContentAreaFilled(true); // or false to not fill
        button1.setBounds(220,360,100, 35);
        button1.addActionListener(this);
        add(button1);

        //CLEAR Button
        button2 = new JButton("CLEAR");
        button2.setFont(new Font("Arial", Font.BOLD, 14));
        button2.setForeground(Color.RED);
        button2.setBackground(Color.RED);
        button2.setOpaque(true);
        button2.setContentAreaFilled(true); // or false to not fill
        button2.setBounds(350,360,100, 35);
        button2.addActionListener(this);
        add(button2);

        //SIN UP Button
        button3 = new JButton("SIGN UP");
        button3.setFont(new Font("Arial", Font.BOLD, 14));
        button3.setForeground(Color.BLUE);
        button3.setBackground(Color.GREEN);
        button3.setOpaque(true);
        button3.setContentAreaFilled(true); // or false to not fill
        button3.setBounds(220,410,230,35);
        button3.addActionListener(this);
        add(button3);



        //add(image2);
        add(image1);
        
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        try{
            if(e.getSource() == button1){
                dispose();
                new Home();
            }else if(e.getSource() == button2){
                textField2.setText("");
                passwordField3.setText("");
            }else if(e.getSource() == button3){
                dispose();
                new Signup();
            }
        }catch(Exception E){
            E.printStackTrace();
        }
    }
}
