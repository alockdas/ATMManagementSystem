package GUI.Balance;

import FileIO.FileHelper;
import GUI.Home.Home;

import javax.swing.*;

import Entity.Account.Account;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Balance extends JFrame implements ActionListener {
    JLabel label1, label2;
    JButton button1;
    Account account;

    public Balance() {
        super("ATM SYSTEM");
        FileHelper.initialize();

        int balance = FileHelper.readBalance();
        account = new Account(balance);  //Use Account class

        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        ImageIcon i1 = new ImageIcon("Image/ATMPic.jpg");
        Image i2 = i1.getImage().getScaledInstance(900, 700, Image.SCALE_SMOOTH);
        JLabel image1 = new JLabel(new ImageIcon(i2));
        image1.setBounds(0, 0, 900, 700);

        label1 = new JLabel("YOUR CURRENT BALANCE");
        label1.setForeground(Color.GREEN);
        label1.setFont(new Font("AvantGarde", Font.BOLD, 22));
        label1.setBounds(140,180,450,40);
        add(label1);

        label2 = new JLabel("৳ " + account.getBalance());  // ✅ show balance via getBalance
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("Arial", Font.BOLD, 20));
        label2.setBounds(150,250,250,30);
        add(label2);

        button1 = new JButton("BACK");
        button1.setForeground(Color.RED);
        button1.setBackground(Color.RED);
        button1.setOpaque(true);
        button1.setContentAreaFilled(true);
        button1.setBounds(380,400,120, 40);
        button1.addActionListener(this);
        add(button1);

        add(image1);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == button1){
            dispose();
            new Home();
        }
    }

    public static void main(String[] args) {
        new Balance();
    }
}
