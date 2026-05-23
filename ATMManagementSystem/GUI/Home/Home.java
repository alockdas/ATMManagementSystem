package GUI.Home;
import javax.swing.*;//JFrame, JButton, JLabel

import GUI.Balance.Balance;
import GUI.Deposit.Deposit;
import GUI.Login.Login;
import GUI.Withdraw.Withdraw;

import java.awt.*;//Color, Font, Image
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Home extends JFrame implements ActionListener{
    JLabel label1, label2, label3;
    JTextField textField2;
    JPasswordField passwordField3;

    JButton button1,button2,button3, button4, button5;
    public Home() {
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

        //Login Interface

        //Welcome message
        label1 = new JLabel("SELECT YOUR TRANSACTION");
        label1.setForeground(Color.GREEN);
        label1.setFont(new Font("AvantGarde", Font.BOLD, 22));
        label1.setBounds(165,170,450,40);
        add(label1);

        //DEPOSITE Button
        button1 = new JButton("DEPOSITE");
        button1.setFont(new Font("Arial", Font.BOLD, 15));
        button1.setForeground(Color.BLUE);
        button1.setBackground(Color.GREEN);
        button1.setOpaque(true);
        button1.setContentAreaFilled(true); // or false to not fill
        button1.setBounds(165,245,130, 40);
        button1.addActionListener(this);
        add(button1);

        //WITHDRAW Button
        button2 = new JButton("WITHDRAW");
        button2.setFont(new Font("Arial", Font.BOLD, 15));
        button2.setForeground(Color.BLUE);
        button2.setBackground(Color.GREEN);
        button2.setOpaque(true);
        button2.setContentAreaFilled(true); // or false to not fill
        button2.setBounds(355,245,130, 40);
        button2.addActionListener(this);
        add(button2);

        //TRANSFER Button
        button3 = new JButton("TRANSFER");
        button3.setFont(new Font("Arial", Font.BOLD, 15));
        button3.setForeground(Color.BLUE);
        button3.setBackground(Color.GREEN);
        button3.setOpaque(true);
        button3.setContentAreaFilled(true); // or false to not fill
        button3.setBounds(165,325,130, 40);
        button3.addActionListener(this);
        add(button3);

        //BALANCE Button
        button4 = new JButton("BALANCE");
        button4.setFont(new Font("Arial", Font.BOLD, 15));
        button4.setForeground(Color.BLUE);
        button4.setBackground(Color.GREEN);
        button4.setOpaque(true);
        button4.setContentAreaFilled(true); // or false to not fill
        button4.setBounds(355,325,130, 40);
        button4.addActionListener(this);
        add(button4);

        //EXIT Button
        button5 = new JButton("EXIT");
        button5.setFont(new Font("Arial", Font.BOLD, 15));
        button5.setForeground(Color.RED);
        button5.setBackground(Color.RED);
        button5.setOpaque(true);
        button5.setContentAreaFilled(true); // or false to not fill
        button5.setBounds(260,400,130, 40);
        button5.addActionListener(this);
        add(button5);

        //add(image2);
        add(image1);
        
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e){
        try{
            if(e.getSource() == button1){
                dispose();
                new Deposit();
            }else if(e.getSource() == button2){
                dispose();
                new Withdraw();
            }else if(e.getSource() == button3){
                
            }else if(e.getSource() == button4){
                dispose();
                new Balance();
            }else if(e.getSource() == button5){
                dispose();
                new Login();
            }
        }catch(Exception E){
            E.printStackTrace();
        }
    }
    public static void main(String[] args) {
        new Home();
    }

}
