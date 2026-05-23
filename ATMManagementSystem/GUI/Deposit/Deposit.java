package GUI.Deposit;

import FileIO.FileHelper;
import GUI.Home.Home;

import javax.swing.*;

import Entity.Account.Account;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Deposit extends JFrame implements ActionListener {
    JLabel label1;
    JTextField textField;
    JButton button1, button2;
    Account account; 

    public Deposit() {
        super("ATM SYSTEM");
        FileHelper.initialize();

        int initialBalance = FileHelper.readBalance(); // read from file
        account = new Account(initialBalance);         // initialize Account

        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Image
        ImageIcon i1 = new ImageIcon("Image/ATMPic.jpg");
        Image i2 = i1.getImage().getScaledInstance(900, 700, Image.SCALE_SMOOTH);
        JLabel image1 = new JLabel(new ImageIcon(i2));
        image1.setBounds(0, 0, 900, 700);

        label1 = new JLabel("ENTER DEPOSIT AMOUNT");
        label1.setForeground(Color.GREEN);
        label1.setFont(new Font("AvantGarde", Font.BOLD, 22));
        label1.setBounds(150,190,440,40);
        add(label1);

        textField = new JTextField(15);
        textField.setBounds(150,240,190,35);
        add(textField);

        button1 = new JButton("DEPOSIT");
        button1.setForeground(Color.BLUE);
        button1.setBackground(Color.GREEN);
        button1.setOpaque(true);
        button1.setContentAreaFilled(true);
        button1.setBounds(380,350,120, 40);
        button1.addActionListener(this);
        add(button1);

        button2 = new JButton("BACK");
        button2.setForeground(Color.RED);
        button2.setBackground(Color.RED);
        button2.setOpaque(true);
        button2.setContentAreaFilled(true);
        button2.setBounds(380,400,120, 40);
        button2.addActionListener(this);
        add(button2);

        add(image1);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            String amountStr = textField.getText();
            if (e.getSource() == button1) {
                if (amountStr.equals("")) {
                    JOptionPane.showMessageDialog(null, "Please enter the amount you want to deposit.");
                    return;
                }

                int amount = Integer.parseInt(amountStr);

                if (amount < 0) {
                    JOptionPane.showMessageDialog(null, "Please enter a positive amount.");
                } else {
                    if (account.getMoneyDiposite(amount)) {
                        FileHelper.writeBalance((int) account.getBalance());
                        JOptionPane.showMessageDialog(null, "Deposit successful! New balance: " + account.getBalance());
                    } else {
                        JOptionPane.showMessageDialog(null, "Deposit failed.");
                    }
                }
            } else if (e.getSource() == button2) {
                dispose();
                new Home();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Deposit();
    }
}
